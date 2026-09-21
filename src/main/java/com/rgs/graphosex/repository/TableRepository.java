package com.rgs.graphosex.repository;

import com.rgs.graphosex.entity.TableEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.tinkerpop.gremlin.process.traversal.dsl.graph.GraphTraversalSource;
import org.apache.tinkerpop.gremlin.structure.Vertex;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.NoSuchElementException;

@Slf4j
@Repository
@RequiredArgsConstructor
public class TableRepository {

    private final GraphTraversalSource g;

    public List<Vertex> getByNameAndSnapshotId(String snapshotId) {
        return g.V()
                .hasLabel("Table")
                .has("snapshotId", snapshotId)
                .toList();
    }

    public Vertex getByNameAndSnapshotId(TableEntity table) {
        try {
            return g.V()
                    .hasLabel("Table")
                    .has("name", table.getName())
                    .has("snapshotId", table.getSnapshotId())
                    .next();

        } catch (NoSuchElementException e) {
            log.warn("---> Error occurred while fetching table: {}, snapshotId: {}", table.getName(), table.getSnapshotId());
            return null;
        }
    }

    public Vertex insert(TableEntity table) {
        Vertex response = null;

        response = getByNameAndSnapshotId(table);

        if(response != null) {
            log.info("---> Table already exists: {}, snapshotId: {}", table.getName(), table.getSnapshotId());
            return response;
        }

        response = g.addV("Table")
                .property("name", table.getName())
                .property("snapshotId", table.getSnapshotId())
                .next();
        log.info("---> Inserted table: {}, snapshotId: {}", table.getName(), table.getSnapshotId());
        return response;

    }

}
