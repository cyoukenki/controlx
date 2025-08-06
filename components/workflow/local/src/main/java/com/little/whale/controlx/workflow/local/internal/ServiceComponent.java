package com.little.whale.controlx.workflow.local.internal;

import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Component(service = ServiceComponent.class, immediate = true)
public class ServiceComponent {
    public static BundleContext bundleContext = null;

    private static final Logger LOGGER = LoggerFactory.getLogger(ServiceComponent.class);

    public void start(BundleContext context) {
        LOGGER.info("Starting the {} bundle!", ServiceComponent.class);
        bundleContext = context;
    }
    



}
