package com.roo.dao;

import java.util.List;

import com.roo.pojo.Product;

public interface ProductDao {
public boolean addProduct(Product p);
public boolean deleteProduct(int pid);
public boolean updateProduct(Product p);
public Product searchProduct(int pid);
public List<Product> getAllProduct();
}
