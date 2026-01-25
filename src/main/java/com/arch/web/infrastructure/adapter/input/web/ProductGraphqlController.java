package com.arch.web.infrastructure.adapter.input.web;

import com.arch.web.application.dto.ProductRequest;
import com.arch.web.application.dto.ProductResponse;
import com.arch.web.application.port.input.ProductInputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Controller
@RequiredArgsConstructor
public class ProductGraphqlController {
    private final ProductInputPort productInputPort;

    @QueryMapping
    public Mono<ProductResponse> product(@Argument Long id) {
        return productInputPort.getProductById(id);
    }

    @QueryMapping
    public Flux<ProductResponse> products() {
        return productInputPort.getAllProducts();
    }

    @MutationMapping
    public Mono<ProductResponse> createProduct(
            @Argument("input") ProductRequest productRequest
    ) {
        return productInputPort.createProduct(productRequest);
    }

    @MutationMapping
    public Mono<ProductResponse> updateProduct(
            @Argument Long id,
            @Argument ProductRequest productRequest
    ) {
        return productInputPort.updateProduct(id, productRequest);
    }

    @MutationMapping
    public Mono<Void> deleteProduct(@Argument Long id) {
        return productInputPort.deleteProduct(id);
    }

}
