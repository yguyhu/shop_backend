package com.abc.ecommerce_backend.service;

import com.abc.ecommerce_backend.entity.Product;
import com.abc.ecommerce_backend.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // 获取所有商品
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // 根据ID获取商品
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // 创建商品
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    // 更新商品
    public Product updateProduct(Long id, Product productDetails) {
        return productRepository.findById(id)
                .map(product -> {
                    product.setName(productDetails.getName());
                    product.setDescription(productDetails.getDescription());
                    product.setPrice(productDetails.getPrice());
                    product.setStock(productDetails.getStock());
                    product.setCategory(productDetails.getCategory());
                    product.setImageUrl(productDetails.getImageUrl());
                    product.setIsActive(productDetails.getIsActive());
                    return productRepository.save(product);
                })
                .orElseThrow(() -> new RuntimeException("商品不存在，ID: " + id));
    }

    // 删除商品
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // 搜索商品
    public List<Product> searchProducts(String keyword) {
        return productRepository.findByNameContainingIgnoreCase(keyword);
    }

    // 根据分类获取商品
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    // 获取活跃商品
    public List<Product> getActiveProducts() {
        return productRepository.findByIsActiveTrue();
    }

    // 减少库存
    @Transactional
    public void decreaseProductStock(Long productId, Integer quantity) {
        int updatedRows = productRepository.decreaseStock(productId, quantity);
        if (updatedRows == 0) {
            throw new RuntimeException("库存不足或商品不存在");
        }
    }

    // 增加库存
    public Product increaseProductStock(Long productId, Integer quantity) {
        return productRepository.findById(productId)
                .map(product -> {
                    product.setStock(product.getStock() + quantity);
                    return productRepository.save(product);
                })
                .orElseThrow(() -> new RuntimeException("商品不存在，ID: " + productId));
    }

    // 根据价格范围查询
    public List<Product> getProductsByPriceRange(Double minPrice, Double maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }

    // 统计分类商品数量
    public Long countProductsByCategory(String category) {
        return productRepository.countByActiveCategory(category);
    }
}
