/*
 *  Copyright 2015 Adobe Systems Incorporated
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package com.mysite.core.servlets;

import com.day.cq.commons.jcr.JcrConstants;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.theaemmaven.store.GetProductRequest;
import com.theaemmaven.store.Product;
import com.theaemmaven.store.ProductsPortService;

import org.apache.cxf.frontend.ClientProxy;
import org.apache.cxf.message.Message;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.HttpConstants;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.api.servlets.SlingSafeMethodsServlet;
import org.apache.sling.servlets.annotations.SlingServletResourceTypes;
import org.apache.sling.servlets.post.JSONResponse;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.propertytypes.ServiceDescription;

import javax.servlet.Servlet;
import javax.servlet.ServletException;
import java.io.IOException;

/**
 * Servlet that writes some sample content into the response. It is mounted for
 * all resources of a specific Sling resource type. The
 * {@link SlingSafeMethodsServlet} shall be used for HTTP methods that are
 * idempotent. For write operations use the {@link SlingAllMethodsServlet}.
 */
@Component(service = { Servlet.class })
@SlingServletResourceTypes(resourceTypes = "mysite/components/page", methods = HttpConstants.METHOD_GET, extensions = "txt")
@ServiceDescription("Simple Demo Servlet")
public class SimpleServlet extends SlingSafeMethodsServlet {

        private static final long serialVersionUID = 1L;

        @Override
        protected void doGet(final SlingHttpServletRequest req,
                        final SlingHttpServletResponse resp) throws ServletException, IOException {

                resp.setContentType(JSONResponse.RESPONSE_CONTENT_TYPE);
                var product = getProduct("my-product-123");
                new ObjectMapper().writeValue(resp.getOutputStream(), product);

        }

        private Product getProduct(final String sku) {

                // final var wsdl = this.getClass().getResource("/products.wsdl");
                final var port = new ProductsPortService(/* wsdl */)
                                .getProductsPortSoap12();

                final var clientContext = ClientProxy
                                .getClient(port)
                                .getRequestContext();
                clientContext
                                .put(Message.ENDPOINT_ADDRESS, "http://localhost:8080/service/products");

                final var productRequest = new GetProductRequest();
                productRequest.setSku(sku);
                final var productResponse = port.getProduct(productRequest);
                return productResponse.getProduct();
        }
}
