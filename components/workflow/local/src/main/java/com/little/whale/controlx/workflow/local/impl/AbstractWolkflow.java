package com.little.whale.controlx.workflow.local.impl;

import org.apache.camel.CamelContext;
import org.apache.camel.core.osgi.OsgiDefaultCamelContext;
import org.osgi.framework.ServiceRegistration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.little.whale.controlx.workflow.core.models.WorkflowEntity;
import com.little.whale.controlx.workflow.core.models.WorkflowNode;
import com.little.whale.controlx.workflow.core.spi.Workflow;
import com.little.whale.controlx.workflow.local.internal.ServiceComponent;

public abstract class AbstractWolkflow implements Workflow {

    private WorkflowEntity parameters;

    private static final Logger LOGGER = LoggerFactory.getLogger(AbstractWolkflow.class);

    protected CamelContext camelContext = new OsgiDefaultCamelContext(ServiceComponent.bundleContext);
    protected ServiceRegistration<CamelContext> serviceRegistration;

    @Override
    public void start() throws Exception {
        LOGGER.info("Starting workflow {}...", parameters.getId());
        camelContext.getRouteController().startAllRoutes();

    }

    @Override
    public void stop() throws Exception {
        LOGGER.info("Stopping workflow:{}", parameters.getId());
        camelContext.getRouteController().stopAllRoutes();
    }

    @Override
    public WorkflowEntity get() throws Exception {
        return this.parameters;
    }

    @Override
    public void setParameters(WorkflowEntity parameters) throws Exception {
        this.parameters = parameters;
    }

    @Override
    public boolean isRunning() {

        return camelContext.isStarted();
    }

    @Override
    public void uninstall() throws Exception {
        this.stop();
        this.camelContext.stop();
        this.camelContext.shutdown();
        if (serviceRegistration != null) {
            this.serviceRegistration.unregister();
        }
    }



    // String xmlRoute = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" +
    // "<routes xmlns=\"http://camel.apache.org/schema/spring\">" +
    // "    <route>" +
    // "        <from uri=\"timer:input?period=100\"/>" +
    // "<log message=\"aaaaa\"/>" +
    // "    </route>" +
    // "</routes>";
    public String toCamelRoutes() {
        StringBuilder xmlRoute = new StringBuilder();
        // header
        xmlRoute.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        xmlRoute.append("<routes xmlns=\"http://camel.apache.org/schema/spring\">");
        xmlRoute.append("<route id=\""+parameters.getName()+parameters.getId()+"\""+"autoStartup=\"false\""+">");
        // content

        for (int i = 0; i < parameters.getSteps().size(); i++) {
            WorkflowNode node = parameters.getSteps().get(i);
            if (i == 0 && !node.getType().equals("from")) {
                LOGGER.error("The first step of the workflow must be of the \"from\" type(id:{})", parameters.getId());
                break;
            }
            String stepStr = "";

            if(node.getUri().isEmpty() || node.getUri() == null){
                stepStr += "<"+node.getType();
            }else{
                stepStr += "<"+node.getType()+" uri=\""+node.getName()+":"+node.getUriParameter()+"?";
            }
            
             
            if(node.getProperties() != null && node.getProperties().keySet().size()>0){
                for (String key : node.getProperties().keySet()) {
                    stepStr += key+"="+node.getProperties().get(key).toString()+"&";
                }
                if(stepStr.endsWith("&")){
                    stepStr = stepStr.substring(0, stepStr.length()-1);
                }
            }
            stepStr += "\">";
            LOGGER.debug(stepStr);
            xmlRoute.append(stepStr);
        }



        // foot
        xmlRoute.append("</route>");
        xmlRoute.append("</routes>");

        return xmlRoute.toString();

    }

}
