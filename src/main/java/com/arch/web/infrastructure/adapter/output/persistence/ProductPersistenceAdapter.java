package com.arch.web.infrastructure.adapter.output.persistence;

import com.arch.web.application.port.output.ProductOutputPort;
import com.arch.web.domain.model.Product;
import com.arch.web.infrastructure.adapter.output.persistence.entity.ProductEntity;
import com.arch.web.infrastructure.adapter.output.persistence.mapper.ProductMapper;
import com.arch.web.infrastructure.adapter.output.persistence.repository.ProductR2DBCRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class ProductPersistenceAdapter implements ProductOutputPort {

    private final ProductR2DBCRepository productR2DBCRepository;
    private final ProductMapper productMapper;

    @Override
    public Mono<Product> findById(Long id) {
        return productR2DBCRepository.findById(id)
                .map(productMapper::toDomain);
    }

    @Override
    public Flux<Product> findAll() {
        return productR2DBCRepository.findAll()
                .map(productMapper::toDomain);
    }

    @Override
    public Mono<Product> save(Product product) {
        ProductEntity entity = productMapper.toEntity(product);
        return productR2DBCRepository.save(entity)
                .map(productMapper::toDomain);
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return productR2DBCRepository.deleteById(id);
    }

    @Override
    public Mono<Product> update(Product product) {
        ProductEntity entity = productMapper.toEntity(product);
        return productR2DBCRepository.save(entity)
                .map(productMapper::toDomain);
    }
}
