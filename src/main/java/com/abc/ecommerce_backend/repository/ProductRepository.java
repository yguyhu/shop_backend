package com.abc.ecommerce_backend.repository;

import com.abc.ecommerce_backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // 根据名称查找商品
    List<Product> findByName(String name);

    // 根据名称模糊搜索（忽略大小写）
    List<Product> findByNameContainingIgnoreCase(String name);

    // 根据分类查找商品
    List<Product> findByCategory(String category);

    // 查找活跃商品
    List<Product> findByIsActiveTrue();

    // 根据价格范围查找商品
    List<Product> findByPriceBetween(Double minPrice, Double maxPrice);

    // 根据库存数量查找商品
    List<Product> findByStockGreaterThan(Integer stock);

    // 根据名称和分类查找
    List<Product> findByNameAndCategory(String name, String category);

    // 查找价格低于指定值的商品
    List<Product> findByPriceLessThanEqual(Double maxPrice);

    // 根据名称查找（忽略大小写）
    Optional<Product> findByNameIgnoreCase(String name);

    // 自定义查询：根据价格降序排列活跃商品
    @Query("SELECT p FROM Product p WHERE p.isActive = true ORDER BY p.price DESC")
    List<Product> findAllActiveProductsOrderByPriceDesc();

    // 自定义查询：更新库存
    @Modifying
    @Query("UPDATE Product p SET p.stock = p.stock - :quantity WHERE p.id = :id AND p.stock >= :quantity")
    int decreaseStock(@Param("id") Long id, @Param("quantity") Integer quantity);

    // 统计某个分类的商品数量
    @Query("SELECT COUNT(p) FROM Product p WHERE p.category = :category AND p.isActive = true")
    Long countByActiveCategory(@Param("category") String category);

    // 根据多个ID查找商品
    List<Product> findByIdIn(List<Long> ids);
}