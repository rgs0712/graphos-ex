package com.rgs.graphosex.repository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.tinkerpop.gremlin.process.traversal.dsl.graph.GraphTraversal;
import org.apache.tinkerpop.gremlin.process.traversal.dsl.graph.GraphTraversalSource;
import org.apache.tinkerpop.gremlin.structure.Vertex;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Slf4j
@Repository
@RequiredArgsConstructor
public class GraphRepository {

    private final GraphTraversalSource g;

    public void addTest(){
        Vertex person = g.addV("Person")
                .property("name", "Rafael").next();

        Vertex software = g.addV("Software")
                .property("name", "GraphDatabase").next();

        g.addE("Created")
                .from(person)
                .to(software);

        GraphTraversal<Vertex, Map<Object, Object>> vertexMapGraphTraversal = g.V()
                .has("Person", "name", "Rafael")
                .out("Created")
                .valueMap();
        log.info("---> Response test:{}", vertexMapGraphTraversal);
    }

}
