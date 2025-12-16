package com.arch.web.application.port.input;

import com.arch.web.application.dto.ProductRequest;
import com.arch.web.application.dto.ProductResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductInputPort {

    Mono<ProductResponse> createProduct(ProductRequest productRequest);
    Mono<ProductResponse> getProductById(Long id);
    Flux<ProductResponse> getAllProducts();
    Mono<ProductResponse> updateProduct(Long id, ProductRequest productRequest);
    Mono<Void> deleteProduct(Long id);

}