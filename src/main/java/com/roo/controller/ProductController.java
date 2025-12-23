package com.roo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.roo.daoimpl.ProductDaoImpl;
import com.roo.pojo.Product;
@RestController
public class ProductController {
@Autowired
ProductDaoImpl productDaoImpl;

@PostMapping("/addProduct")
private String addPd(@RequestBody Product p)
{
  if(productDaoImpl.addProduct(p))
  {
	  return "Product Added Successfully";
  }
  else {
	  return "Product not Added";
  } 
}

@PostMapping("/update")
public String updatePd(@RequestBody Product p)
{
	if(productDaoImpl.updateProduct(p))
	{
		return "Updated Successfully";
	}
	else
	{
		return "Not Updated";
	}
}

@PostMapping("/delete")
public String deletePd(@RequestParam int pid)
{
	if(productDaoImpl.deleteProduct(pid))
	{
		return "delete Successfully";
	}
	else
	{
		return "Not delete";
	}
}

@PostMapping("/search")
public Product searchPd(@RequestParam int pid)
{
	Product pd=productDaoImpl.searchProduct(pid);
	if(pd!=null)
		return pd;
	else
		return null;
}
@GetMapping("/getAll")
public List<Product> getAllpd(){
	List<Product> list=productDaoImpl.getAllProduct();
     if(list.size()>0)
	     return list;
     else
    	     return null;
}
}
