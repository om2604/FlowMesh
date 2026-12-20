package com.flowmesh.dto;

import com.flowmesh.enums.WorkFlowStatus;

public class WorkFlowRequestDTO {

    private String name;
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
