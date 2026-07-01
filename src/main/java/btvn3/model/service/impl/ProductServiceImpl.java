package btvn3.model.service.impl;

import btvn3.model.entity.Product;
import btvn3.model.service.IProductService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements IProductService {

    List<Product> products = new ArrayList<>(
            List.of(
                    new Product(1, "Laptop", 1500),
                    new Product(2, "Mouse", 20),
                    new Product(3, "Keyboard", 35)
            )
    );

    @Override
    public List<Product> getAllProducts() {
        return products;
    }

    @Override
    public Product findById(Integer id) {
        return products.stream().filter(s -> s.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public Product addProduct(Product product) {
        Optional<Product> max = products.stream().max(Comparator.comparingInt(Product::getId));
        int newId = max.isPresent() ? max.get().getId() + 1 : 1;
        Product temp = new Product(newId,product.getName(),product.getPrice());
        products.add(temp);
        return temp;
    }

    @Override
    public void deleteProduct(Integer id) {
        products.removeIf(product -> product.getId().equals(id));
    }

    @Override
    public Product updateProduct(Integer id, Product product) {
        Product update = findById(id);
        if(update!=null){
            update.setName(product.getName());
            update.setPrice(product.getPrice());
        }

        return update;
    }
}
