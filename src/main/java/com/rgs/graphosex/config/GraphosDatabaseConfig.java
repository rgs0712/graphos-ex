package com.rgs.graphosex.config;

import lombok.RequiredArgsConstructor;
import org.apache.tinkerpop.gremlin.driver.Cluster;
import org.apache.tinkerpop.gremlin.driver.remote.DriverRemoteConnection;
import org.apache.tinkerpop.gremlin.process.traversal.AnonymousTraversalSource;
import org.apache.tinkerpop.gremlin.process.traversal.dsl.graph.GraphTraversalSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GraphosDatabaseConfig {
    @Value("${graphos.database.host}")
    private String host;
    @Value("${graphos.database.port}")
    private int port;

    @Bean
    public Cluster gremlinCluster() {
        return Cluster.build()
                .addContactPoint(host)
                .port(port)
                .enableSsl(false)
                .create();
    }
    @Bean
    public GraphTraversalSource graphTraversalSource(Cluster gremlinCluster) {
        return AnonymousTraversalSource.traversal()
                .withRemote(DriverRemoteConnection.using(gremlinCluster));
    }
}
