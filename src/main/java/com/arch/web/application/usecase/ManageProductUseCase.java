package com.arch.web.application.usecase;

import com.arch.web.application.dto.ProductRequest;
import com.arch.web.application.dto.ProductResponse;
import com.arch.web.application.port.input.ProductInputPort;
import com.arch.web.application.port.output.ProductOutputPort;
import com.arch.web.domain.model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ManageProductUseCase implements ProductInputPort {

    private final ProductOutputPort productOutputPort;

    @Override
    public Mono<ProductResponse> createProduct(ProductRequest productRequest) {
        Product product = new Product();
        product.setName(productRequest.getName());
        product.setDescription(productRequest.getDescription());
        product.setPrice(productRequest.getPrice());
        product.setStock(productRequest.getStock());
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());

        return productOutputPort.save(product)
                .map(this::toProductResponse);
    }

    @Override
    public Mono<ProductResponse> getProductById(Long id) {
        return productOutputPort.findById(id)
                .map(this::toProductResponse);
    }

    @Override
    public Flux<ProductResponse> getAllProducts() {
        return productOutputPort.findAll()
                .map(this::toProductResponse);
    }

    @Override
    public Mono<ProductResponse> updateProduct(Long id, ProductRequest productRequest) {
        return productOutputPort.findById(id)
                .flatMap(existingProduct -> {
                    existingProduct.setName(productRequest.getName());
                    existingProduct.setDescription(productRequest.getDescription());
                    existingProduct.setPrice(productRequest.getPrice());
                    existingProduct.setStock(productRequest.getStock());
                    existingProduct.setUpdatedAt(LocalDateTime.now());
                    return productOutputPort.update(existingProduct);
                })
                .map(this::toProductResponse);
    }

    @Override
    public Mono<Void> deleteProduct(Long id) {
        return productOutputPort.deleteById(id);
    }

    private ProductResponse toProductResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stock(product.getStock())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .build();
    }
}
