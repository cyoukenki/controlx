package com.little.whale.controlx.workflow.core.api;

import java.util.List;

import com.little.whale.controlx.workflow.core.models.WorkflowEntity;
import com.little.whale.controlx.workflow.core.spi.Workflow;

/*
 * WorkflowManager interface for managing workflows.
 * It provides methods to create, update, delete, and retrieve workflows.
 */
public interface WorkflowManager {

    /*
     * createWorkflow: Creates a new workflow with the given parameters.
     * @param workflowParams The parameters for the workflow to be created.
     */
    public void createWorkflow(WorkflowEntity workflowParams) throws Exception;
    /*
     * updateWorkflow: Updates an existing workflow with the given parameters.
     * @param workflowParams The parameters for the workflow to be updated.
     */
    public void updateWorkflow(WorkflowEntity workflowParams) throws Exception;
    /*
     * deleteWorkflow: Deletes a workflow by its ID.
     * @param id The ID of the workflow to be deleted.
     */
    public void deleteWorkflow(long id) throws Exception;
    /*
     * getWorkflow: Retrieves a workflow by its ID.
     * @param id The ID of the workflow to be retrieved.
     * @return The Workflow object corresponding to the given ID.
     */
    public Workflow getWorkflow(long id) throws Exception;
    /*
     * getAllWorkflows: Retrieves all workflows.
     * @return A list of Workflow objects.
     */
    public List<Workflow> getWorkflow() throws Exception;
    
    
}
