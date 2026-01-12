package org.example.projecttask2.product.service;


import org.example.projecttask2.product.api.request.UpdateProductRequest;
import org.example.projecttask2.product.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.example.projecttask2.product.api.request.ProductRequest;
import org.example.projecttask2.product.api.response.ProductResponse;
import org.example.projecttask2.product.domain.Product;
import org.example.projecttask2.product.support.ProductMapper;
import org.example.projecttask2.product.support.ProductExceptionSupplier;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductService(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    public ProductResponse create(ProductRequest productRequest) {
        Product product = productRepository.save(productMapper.toProduct(productRequest));
        return productMapper.toProductResponse(product);
    }

    public ProductResponse find(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound(id));
        return productMapper.toProductResponse(product);
    }

    public ProductResponse update(Long id, UpdateProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound(id));

        productRepository.save(productMapper.toProduct(product, request));
        return productMapper.toProductResponse(product);
    }

    public List<ProductResponse> findAll() {
        return productRepository.findAll().stream()
                .map(productMapper::toProductResponse)
                .toList();
    }

    public void delete(Long id) {
        productRepository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound(id));
        productRepository.deleteById(id);
    }
}

