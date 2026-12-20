package com.flowmesh.dto;

import com.flowmesh.enums.WorkFlowStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class WorkFlowRequestDTO {

    @NotBlank(message = "Workflow name is required!")
    @Size(max = 100, message = "Workflow name cannot exceed 100 characters")
    private String name;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;
    private WorkFlowStatus status;

    public WorkFlowRequestDTO() {
    }

    public WorkFlowRequestDTO(String name, String description, WorkFlowStatus status) {
        this.name = name;
        this.description = description;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public WorkFlowStatus getStatus() {
        return status;
    }

    public void setStatus(WorkFlowStatus status) {
        this.status = status;
    }
}
