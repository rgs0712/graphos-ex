package com.rgs.graphosex.service;

import com.rgs.graphosex.entity.TableEntity;
import com.rgs.graphosex.repository.TableRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.tinkerpop.gremlin.structure.Vertex;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TableService {

    private final TableRepository tableRepository;

    public void insertTable(TableEntity tableEntity) {
        tableRepository.insert(tableEntity);
    }

    public Vertex getTableByNameAndSnapshotId(String name, String snapshotId) {

        TableEntity table = TableEntity.builder()
                .name(name)
                .snapshotId(snapshotId)
                .build();
        Vertex byNameAndSnapshotId = tableRepository.getByNameAndSnapshotId(table);
        Iterator<Object> values = byNameAndSnapshotId.value("name");
        return byNameAndSnapshotId;
    }
    public List<TableEntity> getTablesBySnapshotId(String snapshotId) {
        List<TableEntity> response = new ArrayList<>();
        List<Vertex> tableList = tableRepository.getByNameAndSnapshotId(snapshotId);

        tableList.forEach(table -> {
            TableEntity tableEntity = TableEntity.builder()
                    .name(table.value("name"))
                    .snapshotId(table.value("snapshotId"))
                    .build();
            response.add(tableEntity);
        });
        return response;
    }

}
