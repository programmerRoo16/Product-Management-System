package com.roo.daoimpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.roo.config.ProductRepository;
import com.roo.dao.ProductDao;
import com.roo.pojo.Product;

import jakarta.transaction.Transactional;
@Component
public class ProductDaoImpl implements ProductDao{
    
	@Autowired
	private ProductRepository pRepository;
	@Override
	@Transactional
	public boolean addProduct(Product p) {
		try {
			pRepository.save(p);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public boolean deleteProduct(int pid) {
		try {
			pRepository.deleteById(pid);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	

	@Override
	public boolean updateProduct(Product p) {
		try {
			Optional<Product>op=pRepository.findById(p.getPid());
			if(op.isPresent()) {
				pRepository.save(p);
			}
			else{return false;}
		} catch (Exception e) {
	        return false;
		}
		return false;
	}

	@Override
	public Product searchProduct(int pid) {
		Optional<Product>op=pRepository.findById(pid);
		if(op.isPresent()) {
			return op.get();
		}
		else
		return null;
	}

	@Override
	public List<Product> getAllProduct() {
//		List<Product> list=new ArrayList<Product>();
		try {
			List<Product> list=(List<Product>)pRepository.findAll();
			if(list.size()>0)
			return list;
			else
				return null;
		} catch (Exception e) {
		      return null;
		}
		
	}

}
