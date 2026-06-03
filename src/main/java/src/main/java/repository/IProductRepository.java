package src.main.java.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import src.main.java.entity.ProductEntity;

public interface IProductRepository extends JpaRepository<ProductEntity,Integer>{
public ProductEntity findByProductCode(String productCode);
}
