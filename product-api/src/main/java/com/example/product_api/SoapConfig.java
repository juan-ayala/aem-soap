package com.example.product_api;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.config.annotation.WsConfigurer;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;
import jakarta.servlet.Servlet;

@EnableWs
@Configuration
public class SoapConfig implements WsConfigurer {

    @Bean
    ServletRegistrationBean<Servlet> messageDispatcherServlet(final ApplicationContext applicationContext) {

        return new ServletRegistrationBean<>(new MessageDispatcherServlet() {
            {
                setApplicationContext(applicationContext);
                setTransformWsdlLocations(true);
            }
        }, "/service/*");
    }

    @Bean(name = "productDetailsWsdl")
    DefaultWsdl11Definition defaultWsdl11Definition(final XsdSchema productSchema) {

        return new DefaultWsdl11Definition() {
            {
                setPortTypeName("ProductDetailsPort");
                setLocationUri("/service/product-details");
                setTargetNamespace("http://www.theaemmaven.com/store");
                setSchema(productSchema);
            }
        };
    }

    @Bean
    XsdSchema productSchema() {
        return new SimpleXsdSchema(new ClassPathResource("product.xsd"));
    }
}