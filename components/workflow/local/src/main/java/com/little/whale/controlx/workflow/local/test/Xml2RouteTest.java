package com.little.whale.controlx.workflow.local.test;

import java.io.ByteArrayInputStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;

import org.apache.camel.CamelContext;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.core.osgi.OsgiDefaultCamelContext;
import org.apache.camel.impl.DefaultCamelContext;
import org.apache.camel.model.ModelCamelContext;
import org.apache.camel.model.RouteDefinition;
import org.apache.camel.model.RoutesDefinition;
import org.apache.camel.xml.jaxb.JaxbHelper;

import com.little.whale.controlx.workflow.local.internal.ServiceComponent;

public class Xml2RouteTest {

    protected static CamelContext camelContext = new DefaultCamelContext();

    public static void main(String[] args) throws Exception {
        String xmlRoute = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" +
                "<routes xmlns=\"http://camel.apache.org/schema/spring\">" +
                "    <route>" +
                "        <from uri=\"timer:input?period=100\"/>" +
                "<log message=\"aaaaa\"/>" +
                "    </route>" +
                "</routes>";

        RoutesDefinition routes = JaxbHelper.loadRoutesDefinition(camelContext,
                new ByteArrayInputStream(xmlRoute.getBytes(StandardCharsets.UTF_8)));

        ((ModelCamelContext) camelContext).addRouteDefinitions(routes.getRoutes());


        camelContext.start();
        // 将路由添加到 CamelContext

        Thread.sleep(2000);
    }
}
