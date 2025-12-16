package com.arch.web.infrastructure.adapter.output.persistence.repository;

import com.arch.web.infrastructure.adapter.output.persistence.entity.ProductEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductR2DBCRepository extends ReactiveCrudRepository<ProductEntity, Long> {
}
