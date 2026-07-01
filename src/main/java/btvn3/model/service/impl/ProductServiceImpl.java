package btvn3.model.service.impl;

import btvn3.model.entity.Product;
import btvn3.model.service.IProductService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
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
}
