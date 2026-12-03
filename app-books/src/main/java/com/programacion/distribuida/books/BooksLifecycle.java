package com.programacion.distribuida.books;

import io.quarkus.runtime.ShutdownEvent;
import io.quarkus.runtime.StartupEvent;
import io.vertx.core.Vertx;
import io.vertx.ext.consul.ConsulClient;
import io.vertx.ext.consul.ConsulClientOptions;
import io.vertx.ext.consul.ServiceOptions;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.jboss.logging.Logger;

import java.net.InetAddress;
import java.net.UnknownHostException;

@ApplicationScoped
public class BooksLifecycle {

    private static final Logger LOG = Logger.getLogger(BooksLifecycle.class);

    /** Si Consul aun no esta levantado se reintenta el registro cada 2 segundos. */
    private static final long RETRY_DELAY_MS = 2_000L;

    @Inject
    @ConfigProperty(name = "consul.host", defaultValue = "127.0.0.1")
    String consulHost;

    @Inject
    @ConfigProperty(name = "consul.port", defaultValue = "8500")
    Integer consulPort;

    @Inject
    @ConfigProperty(name = "quarkus.http.port", defaultValue = "8080")
    Integer appPort;

    @Inject
    @ConfigProperty(name = "app.name", defaultValue = "app-books")
    String appName;

    private final String ipAddress = InetAddress.getLocalHost().getHostAddress();

    private String serviceId;
    private ConsulClient client;
    private volatile long retryTimer = -1L;

    public BooksLifecycle() throws UnknownHostException {
    }

    @PostConstruct
    public void construct() {
        serviceId = "%s-%s:%d".formatted(appName, ipAddress, appPort);
    }

    public void init(@Observes StartupEvent event, Vertx vertx) {
        LOG.infof("%s is starting...", appName);

        client = ConsulClient.create(vertx, new ConsulClientOptions()
                .setHost(consulHost)
                .setPort(consulPort));

        ServiceOptions serviceOptions = new ServiceOptions()
                .setName(appName)
                .setId(serviceId)
                .setAddress(ipAddress)
                .setPort(appPort);

        register(vertx, serviceOptions);
    }

    private void register(Vertx vertx, ServiceOptions serviceOptions) {
        client.registerService(serviceOptions)
                .onSuccess(v -> LOG.infof("Service registered in Consul with ID: %s", serviceId))
                .onFailure(err -> {
                    LOG.warnf("Could not register %s in Consul at %s:%d (%s). Retrying in %d ms...",
                            serviceId, consulHost, consulPort, err.getMessage(), RETRY_DELAY_MS);
                    retryTimer = vertx.setTimer(RETRY_DELAY_MS, id -> register(vertx, serviceOptions));
                });
    }

    public void destroy(@Observes ShutdownEvent event, Vertx vertx) {
        LOG.infof("%s is stopping...", appName);

        if (retryTimer >= 0L) {
            vertx.cancelTimer(retryTimer);
            retryTimer = -1L;
        }

        if (client == null) {
            return;
        }

        client.deregisterService(serviceId)
                .onSuccess(v -> LOG.infof("Service unregistered from Consul with ID: %s", serviceId))
                .onFailure(err -> LOG.warnf("Failed to unregister service from Consul: %s", err.getMessage()));
    }
}
