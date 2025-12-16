package com.arch.web.application.port.output;

import com.arch.web.domain.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductOutputPort {

    Mono<Product> findById(Long id);
    Flux<Product> findAll();
    Mono<Product> save(Product product);
    Mono<Void> deleteById(Long id);
    Mono<Product> update(Product product);

}