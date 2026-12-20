package com.flowmesh.controller;

import com.flowmesh.dto.WorkFlowRequestDTO;
import com.flowmesh.entity.WorkFlow;
import com.flowmesh.service.WorkFlowService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workflow")
public class WorkFlowController {

    private final WorkFlowService workFlowService;

    public WorkFlowController(WorkFlowService workFlowService){
        this.workFlowService = workFlowService;
    }

    //Get all
    @GetMapping("/all")
    public List<WorkFlow> getAllWorkFlow()
    {

        return workFlowService.getAllWorkFlow();
    }

    //Post
    @PostMapping
    public ResponseEntity<WorkFlow> createWorkFLow(@RequestBody WorkFlowRequestDTO dto){
        WorkFlow createdWorkFlow = workFlowService.createWorkFlow(dto);

         return ResponseEntity
                 .status(HttpStatus.CREATED)
                 .body(createdWorkFlow);
    }


    //Get by id
    @GetMapping("/{id}")
    public WorkFlow getWorkFlowById(@PathVariable String id){
        return workFlowService.getWorkFlowById(id);
    }

    //Update by id
    @PutMapping("/{id}")
    public WorkFlow updateWorkFlow(@PathVariable String id, @RequestBody WorkFlow updatedWorkFlow)
    {
        return workFlowService.updateWorkFlow(id, updatedWorkFlow);
    }

    //Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkFlow(@PathVariable String id)
    {
        workFlowService.deleteWorkFlow(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/check")
    public String home(){
        return "welcome";
    }

}
