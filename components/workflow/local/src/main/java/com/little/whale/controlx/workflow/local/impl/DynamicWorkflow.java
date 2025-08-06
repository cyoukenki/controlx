package com.little.whale.controlx.workflow.local.impl;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import org.apache.camel.Exchange;
import org.apache.camel.model.ModelCamelContext;
import org.apache.camel.model.RoutesDefinition;
import org.apache.camel.spi.CamelEvent;
import org.apache.camel.spi.CamelEvent.ExchangeFailedEvent;
import org.apache.camel.support.EventNotifierSupport;
import org.apache.camel.xml.jaxb.JaxbHelper;

import com.little.whale.controlx.workflow.core.models.WorkflowEntity;

public class DynamicWorkflow extends AbstractWolkflow {

    @Override
    public void install() throws Exception {

        RoutesDefinition routes = JaxbHelper.loadRoutesDefinition(camelContext,
                new ByteArrayInputStream(super.toCamelRoutes().getBytes(StandardCharsets.UTF_8)));

        ((ModelCamelContext) camelContext).addRouteDefinitions(routes.getRoutes());

        camelContext.start();

         camelContext.getManagementStrategy().addEventNotifier(new EventNotifierSupport() {
            @Override
            public boolean isEnabled(CamelEvent event) {
                return event instanceof ExchangeFailedEvent;
            }

            @Override
            public void notify(CamelEvent event) throws Exception {
                if (event instanceof ExchangeFailedEvent) {

                    Exchange exchange = ((ExchangeFailedEvent) event).getExchange();
                    // La.setMessage("异常:" + exchange.getException().getMessage()+exchange.getException().getStackTrace()[0]);
                 
                }
            }
        });

    }

    @Override
    public void update(WorkflowEntity workflow) throws Exception {

        
        RoutesDefinition routes = JaxbHelper.loadRoutesDefinition(camelContext,
                new ByteArrayInputStream(super.toCamelRoutes().getBytes(StandardCharsets.UTF_8)));

        ((ModelCamelContext) camelContext).addRouteDefinitions(routes.getRoutes());

        camelContext.start();

    }

}
