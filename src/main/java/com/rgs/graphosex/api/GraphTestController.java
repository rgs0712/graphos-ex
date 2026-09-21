package com.rgs.graphosex.api;

import com.rgs.graphosex.entity.TableEntity;
import com.rgs.graphosex.repository.GraphRepository;
import com.rgs.graphosex.service.TableService;
import lombok.RequiredArgsConstructor;
import org.apache.tinkerpop.gremlin.process.traversal.dsl.graph.GraphTraversalSource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("graph")
@RequiredArgsConstructor
public class GraphTestController {

    private final GraphRepository graphRepository;
    private final TableService tableService;

    @GetMapping(path = "test")
    private String test(){
        graphRepository.addTest();
        return "Test completed";
    }
    @PostMapping(path = "table")
    private ResponseEntity test(@RequestBody TableEntity table){
        tableService.insertTable(table);
        return ResponseEntity.accepted().build();
    }
    @GetMapping(path = "table/{snapshotId}")
    private ResponseEntity getTable(@PathVariable String snapshotId) {
        return ResponseEntity.ok(tableService.getTablesBySnapshotId(snapshotId));
    }


}
