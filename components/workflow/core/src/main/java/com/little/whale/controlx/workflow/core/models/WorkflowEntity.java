package com.little.whale.controlx.workflow.core.models;

import java.util.List;

public class WorkflowEntity {

    private String id;
    private String name;
    private String description;
    private List<WorkflowNode> steps;
    private Boolean isRunning;

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
    public List<WorkflowNode> getSteps() {
        return steps;
    }
    public void setSteps(List<WorkflowNode> steps) {
        this.steps = steps;
    }
    public boolean getIsRunning(){
        return this.isRunning;
    }
    public void setIsRunning(boolean isRunning){
        this.isRunning = isRunning;
    }

    public String toCamelRoutes(){
        StringBuilder xmlRoute = new StringBuilder();
        // header
        xmlRoute.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        xmlRoute.append("<routes xmlns=\"http://camel.apache.org/schema/spring\">");
        xmlRoute.append("<route>");
        // content

        for(int i=0;i < steps.size();i++){
            WorkflowNode node = steps.get(i);
            if(i==0 && !node.getType().equals("from")){

            }

        }
        
        // foot
        xmlRoute.append("</route>");
        xmlRoute.append("</routes>");

        return xmlRoute.toString();

    }
    
}
