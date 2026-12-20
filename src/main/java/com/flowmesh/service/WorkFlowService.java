package com.flowmesh.service;

import com.flowmesh.dto.WorkFlowRequestDTO;
import com.flowmesh.dto.WorkFlowResponseDTO;
import com.flowmesh.entity.WorkFlow;
import com.flowmesh.enums.WorkFlowStatus;
import com.flowmesh.repository.WorkFlowRepository;
import com.flowmesh.exception.WorkFlowNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkFlowService {


    //constructor injection or autowired annotation
    private final WorkFlowRepository workFlowRepository;

    public WorkFlowService(WorkFlowRepository workFlowRepository){
        this.workFlowRepository = workFlowRepository;
    }


    private WorkFlowResponseDTO convertToDTO(WorkFlow workFlow){

        WorkFlowResponseDTO dto = new WorkFlowResponseDTO();

        dto.setId(workFlow.getId());
        dto.setName(workFlow.getName());
        dto.setDescription(workFlow.getDescription());
        dto.setStatus(workFlow.getStatus());
        dto.setCreatedAt(workFlow.getCreatedAt());
        dto.setUpdatedAt(workFlow.getUpdatedAt());

        return dto;
    }

    //save method
    public WorkFlowResponseDTO createWorkFlow(WorkFlowRequestDTO dto){
        WorkFlow workFlow = new WorkFlow();

        workFlow.setName(dto.getName());
        workFlow.setDescription(dto.getDescription());
        workFlow.setStatus(dto.getStatus() != null
                ? dto.getStatus()
                : WorkFlowStatus.DRAFT);

       WorkFlow savedeWorkFLow = workFlowRepository.save(workFlow);

        return convertToDTO(savedeWorkFLow);

    }

    //find all method
    public List<WorkFlowResponseDTO> getAllWorkFlow(){

        List<WorkFlow> workflows = workFlowRepository.findAll();

        return workflows.stream()
                .map(this::convertToDTO)
                .toList();
    }

    //find by id method

    //Old Approach
//    public Optional<WorkFlow> getWorkFlowId(String id){
//        return Optional.ofNullable(workFlowRepository.findById(id)).orElseThrow();
//    }


    //New Approach
    public WorkFlowResponseDTO getWorkFlowById(String id) {

        WorkFlow workflow = workFlowRepository.findById(id)
                .orElseThrow(() -> new WorkFlowNotFoundException("WorkFlow Not Found With Id : " + id));

        return convertToDTO(workflow);
    }

    // update method
    public WorkFlowResponseDTO updateWorkFlow(String id, WorkFlowRequestDTO dto){

        WorkFlow existingWorkFlow = workFlowRepository.findById(id)
                .orElseThrow(()-> new WorkFlowNotFoundException("WorkFlow Not Found With Id : " + id));

        existingWorkFlow.setName(dto.getName());
        existingWorkFlow.setDescription(dto.getDescription());
        existingWorkFlow.setStatus(dto.getStatus());

        WorkFlow updatedWorkFlow = workFlowRepository.save(existingWorkFlow);

        return convertToDTO(updatedWorkFlow);


    }
    //delete
    public void deleteWorkFlow(String id){
        WorkFlow existinfWorkFLow = workFlowRepository.findById(id)
                .orElseThrow(()-> new WorkFlowNotFoundException("WorkFlow Not Found With Id : " + id));

        workFlowRepository.delete(existinfWorkFLow);
    }
}
