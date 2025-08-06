package com.little.whale.controlx.workflow.core.models;

import java.util.Map;

import com.fasterxml.jackson.databind.node.ObjectNode;

public class WorkflowNode {
    private String id;
    private String name;
    private String type;
    private String status;
    private String uri;
    private int order;
    private Map<String, Object> properties;
    private String uriParameter;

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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public String getUri(){
        return this.uri;
    }
    public void setUri(String uri) {
        this.uri = uri;
    }
    public int getOrder() {
        return order;
    }
    public void setOrder(int order) {
        this.order = order;
    }
    public Map<String, Object> getProperties() {
        return properties;
    }
    public void setProperties(Map<String, Object> properties) {
        this.properties = properties;
    }
    public String getUriParameter(){
        return this.uriParameter;
    }
    public void setUriParameter(String uriParameter){
        this.uriParameter = uriParameter;
    }


    public ObjectNode execute(ObjectNode input) {
        // Placeholder for execution logic
        // This method should implement the logic to execute the node with the given input
        return input; // Return the input for now, to be replaced with actual execution result
    }
    
}
