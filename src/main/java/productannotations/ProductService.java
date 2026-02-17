package productannotations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class ProductService implements  ProductManagerDao{
    private ProductManagerDao productmanager;


    @Autowired
    ProductService(ProductManagerDao productmanager)
    {
        this.productmanager=productmanager;
    }


@Override
    public void save(ProductEntity product) {

        if (product == null ||
                product.getPname() == null || product.getPname().trim().isEmpty() ||
                product.getBrand() == null || product.getBrand().trim().isEmpty() ||
                product.getCategory() == null || product.getCategory().trim().isEmpty() ||
                product.getCost() == null || product.getCost() <= 0 ||
                product.getRating() == null || product.getRating() < 0 || product.getRating() > 5 ||
                product.getDisper() == null || product.getDisper() < 0) {

            System.out.println("Invalid Inputs");

        } else {

            productmanager.save(product);

        }
    }


    @Override
    public List<ProductEntity> findAll() {
        return productmanager.findAll() ;
    }

    @Override
    public ProductEntity findById(int id) {
        if(productmanager.exists(id))
        { return productmanager.findById(id);
        }
        else {

            System.out.println("invalid id");
            return null;
        }
    }

    @Override
    public void updateById(ProductEntity product) {
        if(productmanager.exists(product.getId()))
        {
            productmanager.updateById(product);
            return;
        }
        else{
            System.out.println("invalid");
        }
    }

    @Override
    public void deleteById(int id) {
        if(productmanager.exists(id)){
            productmanager.deleteById(id);
        }
        else {
            System.out.println("invalid");
            return;
        }
    }

    @Override
    public List<ProductEntity> sortByCostAsc() {
        return productmanager.sortByCostDesc();
    }

    @Override
    public List<ProductEntity> sortByCostDesc() {
        return productmanager.sortByCostDesc();
    }

    @Override
    public List<ProductEntity> costBetween(int min, int max) {
        return productmanager.costBetween(min,max);
    }

    @Override
    public List<ProductEntity> findByName(String name) {
        return  productmanager.findByName(name);
    }

    @Override
    public List<ProductEntity> findByBrand(String brand) {
        return productmanager.findByBrand(brand);
    }

    @Override
    public List<ProductEntity> sortByRatingDesc() {
        return productmanager.sortByCostDesc();
    }

    @Override
    public boolean exists(int id) {
        return false;
    }
}
