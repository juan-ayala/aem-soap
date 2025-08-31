package com.example.product_api;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.config.annotation.WsConfigurer;
import org.springframework.ws.soap.saaj.SaajSoapMessageFactory;
import org.springframework.ws.transport.http.MessageDispatcherServlet;

import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;
import jakarta.servlet.Servlet;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPConstants;

@EnableWs
@Configuration
public class SoapConfig implements WsConfigurer {

    @Bean
    public SaajSoapMessageFactory messageFactory() throws Exception {

        return new SaajSoapMessageFactory(
                MessageFactory.newInstance(SOAPConstants.SOAP_1_2_PROTOCOL)) {
            {
                afterPropertiesSet();
            }
        };
    }

    @Bean
    ServletRegistrationBean<Servlet> messageDispatcherServlet(final ApplicationContext applicationContext) {

        return new ServletRegistrationBean<>(new MessageDispatcherServlet() {
            {
                setApplicationContext(applicationContext);
                setTransformWsdlLocations(true);
                setMessageFactoryBeanName("messageFactory");
            }
        }, "/service/*");
    }

    @Bean(name = "products")
    DefaultWsdl11Definition defaultWsdl11Definition(final XsdSchema productSchema) {

        return new DefaultWsdl11Definition() {
            {
                setPortTypeName("ProductsPort");
                setLocationUri("/service/products");
                setTargetNamespace("http://www.theaemmaven.com/store");
                setSchema(productSchema);
                setCreateSoap12Binding(true);
                setCreateSoap11Binding(false);
            }
        };
    }

    @Bean
    XsdSchema productSchema() {
        return new SimpleXsdSchema(new ClassPathResource("product.xsd"));
    }
}