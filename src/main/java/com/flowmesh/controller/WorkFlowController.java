package com.flowmesh.controller;

import com.flowmesh.dto.ApiResponse;
import com.flowmesh.dto.WorkFlowRequestDTO;
import com.flowmesh.dto.WorkFlowResponseDTO;
import com.flowmesh.service.WorkFlowService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workflow")
public class WorkFlowController {

    private final WorkFlowService workFlowService;

    public WorkFlowController(WorkFlowService workFlowService) {
        this.workFlowService = workFlowService;
    }

    //Get all
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<WorkFlowResponseDTO>>> getAllWorkFlow() {

        List<WorkFlowResponseDTO> workflows =
                workFlowService.getAllWorkFlow();

        ApiResponse<List<WorkFlowResponseDTO>> response =
                new ApiResponse<>(
                        true,
                        "Workflows fetched successfully",
                        workflows
                );

        return ResponseEntity.ok(response);
    }

    //Post
    @PostMapping
    public ResponseEntity<ApiResponse<WorkFlowResponseDTO>> createWorkFlow(@Valid @RequestBody WorkFlowRequestDTO dto) {
        WorkFlowResponseDTO createdWorkFlow = workFlowService.createWorkFlow(dto);

        ApiResponse<WorkFlowResponseDTO> response =
                new ApiResponse<>(
                        true,
                        "Workflow created successfully",
                        createdWorkFlow
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    //Get by id
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<WorkFlowResponseDTO>> getWorkFlowById(@PathVariable String id) {
        WorkFlowResponseDTO workFlow =
                workFlowService.getWorkFlowById(id);

        ApiResponse<WorkFlowResponseDTO> response =
                new ApiResponse<>(
                        true,
                        "Workflow fetched successfully",
                        workFlow
                );

        return ResponseEntity.ok(response);
    }

    //Update by id
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<WorkFlowResponseDTO>> updateWorkFlow(@PathVariable String id, @Valid @RequestBody WorkFlowRequestDTO dto) {
        WorkFlowResponseDTO updatedWorkFlow =
                workFlowService.updateWorkFlow(id, dto);

        ApiResponse<WorkFlowResponseDTO> response =
                new ApiResponse<>(
                        true,
                        "Workflow updated successfully",
                        updatedWorkFlow
                );

        return ResponseEntity.ok(response);
    }

    //Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteWorkFlow(@PathVariable String id) {
        workFlowService.deleteWorkFlow(id);

        ApiResponse<Void> response =
                new ApiResponse<>(
                        true,
                        "Workflow deleted successfully",
                        null
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/check")
    public String home() {
        return "welcome";
    }

}
