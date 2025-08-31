package com.example.product_api;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.theaemmaven.store.GetProductRequest;
import com.theaemmaven.store.GetProductResponse;
import com.theaemmaven.store.Product;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Endpoint
public class ProductEndpoint {

    private final ProductApiApplication productApiApplication;

    private static final String NAMESPACE_URI = "http://www.theaemmaven.com/store";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetProductRequest")
    @ResponsePayload
    public GetProductResponse getProduct(@RequestPayload GetProductRequest request) {

        return new GetProductResponse() {
            {
                setProduct(new Product() {
                    {
                        var name = request.getSku();
                        setSku(sku);
                        setName(String.format("My Product (%s)", name));
                    }
                });
            }
        };
    }
}
