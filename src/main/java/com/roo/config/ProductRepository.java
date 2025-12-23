package com.roo.config;

import org.springframework.data.repository.CrudRepository;

import com.roo.pojo.Product;

public interface ProductRepository extends CrudRepository<Product, Integer>{

}
