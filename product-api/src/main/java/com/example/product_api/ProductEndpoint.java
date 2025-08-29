package com.example.product_api;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.theaemmaven.store.Product;
import com.theaemmaven.store.ProductDetailsRequest;
import com.theaemmaven.store.ProductDetailsResponse;

@Endpoint
public class ProductEndpoint {

    private final ProductApiApplication productApiApplication;

    private static final String NAMESPACE_URI = "http://www.theaemmaven.com/store";

    ProductEndpoint(ProductApiApplication productApiApplication) {
        this.productApiApplication = productApiApplication;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ProductDetailsRequest")
    @ResponsePayload
    public ProductDetailsResponse getProduct(@RequestPayload ProductDetailsRequest request) {

        var product = new Product() {
            {
                var name = request.getName();
                setName(name);
                setSku(String.format("P-%s", name));
            }
        };

        var response = new ProductDetailsResponse();
        response.setProduct(product);
        return response;
    }
}
