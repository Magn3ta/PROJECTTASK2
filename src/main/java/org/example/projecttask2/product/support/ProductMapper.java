package org.example.projecttask2.product.support;

import org.example.projecttask2.product.api.request.UpdateProductRequest;
import org.springframework.stereotype.Component;
import org.example.projecttask2.product.api.request.ProductRequest;
import org.example.projecttask2.product.api.response.ProductResponse;
import org.example.projecttask2.product.domain.Product;

@Component
public class ProductMapper {

    public Product toProduct(ProductRequest productRequest) {
        return new Product(productRequest.getName());
    }

    public ProductResponse toProductResponse(Product product) {
        return new ProductResponse(product.getId(), product.getName());
    }

    public Product toProduct(Product product, UpdateProductRequest request) {
        product.setName(request.getName());
        return product;
    }
}

