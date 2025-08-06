package com.little.whale.controlx.workflow.core.spi;

import com.little.whale.controlx.workflow.core.models.WorkflowEntity;

public interface Workflow {

    public void install() throws Exception;
    public void uninstall() throws Exception;
    public void start() throws Exception;
    public void stop() throws Exception;
    public void update(WorkflowEntity workflow) throws Exception;
    public WorkflowEntity get() throws Exception;
    public void setParameters(WorkflowEntity parameters) throws Exception;
    public boolean isRunning();

}
