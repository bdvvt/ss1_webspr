package btvn3.model.service;

import btvn3.model.entity.Product;

import java.util.List;

public interface IProductService {
    List<Product> getAllProducts();
    Product findById(Integer id);
    Product addProduct(Product product);
    Product updateProduct(Integer id, Product product);
    void deleteProduct(Integer id);
}
