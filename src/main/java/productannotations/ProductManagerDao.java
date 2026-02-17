package productannotations;

import org.springframework.stereotype.Component;

import java.util.*;
@Component
public interface ProductManagerDao {
    void save(ProductEntity product);
    List<ProductEntity> findAll();
    ProductEntity findById(int id);
    void updateById(ProductEntity product);
   void deleteById(int id);
   List<ProductEntity> sortByCostAsc();
   List<ProductEntity> sortByCostDesc();
   List<ProductEntity> costBetween(int min, int max);
   List<ProductEntity> findByName(String name);
   List<ProductEntity> findByBrand(String brand);
   List<ProductEntity> sortByRatingDesc();
  boolean exists(int id);
}
