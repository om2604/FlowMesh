package com.flowmesh.service;

import com.flowmesh.dto.WorkFlowRequestDTO;
import com.flowmesh.entity.WorkFlow;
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

    //save method
    public WorkFlow createWorkFlow(WorkFlowRequestDTO dto){
        return
                workFlowRepository.save(workFLow);
    }

    //find all method
    public List<WorkFlow> getAllWorkFlow(){
        return workFlowRepository.findAll();
    }

    //find by id method

    //Old Approach
//    public Optional<WorkFlow> getWorkFlowId(String id){
//        return Optional.ofNullable(workFlowRepository.findById(id)).orElseThrow();
//    }


    //New Approach
    public WorkFlow getWorkFlowById(String id) {
        return workFlowRepository.findById(id)
                .orElseThrow(() -> new WorkFlowNotFoundException("WorkFlow Not Found With Id : " + id));
    }

    // update method
    public WorkFlow updateWorkFlow(String id, WorkFlow updatedWorkFlow){

        WorkFlow existingWorkFlow = workFlowRepository.findById(id)
                .orElseThrow(()-> new WorkFlowNotFoundException("WorkFlow Not Found With Id : " + id));

        existingWorkFlow.setName(updatedWorkFlow.getName());
        existingWorkFlow.setDescription(updatedWorkFlow.getDescription());
        existingWorkFlow.setStatus(updatedWorkFlow.getStatus());

        return workFlowRepository.save(existingWorkFlow);


    }
    //delete
    public void deleteWorkFlow(String id){
        WorkFlow existinfWorkFLow = workFlowRepository.findById(id)
                .orElseThrow(()-> new WorkFlowNotFoundException("WorkFlow Not Found With Id : " + id));

        workFlowRepository.delete(existinfWorkFLow);
    }
}
