package com.roo.pojo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "product")
public class Product {
@Id
private int pid;
private String pname;
private int quantity;
private double price;
public Product() {
	super();
	
}
public Product(int pid, String pname, int quantity, double price) {
	super();
	this.pid = pid;
	this.pname = pname;
	this.quantity = quantity;
	this.price = price;
}
public int getPid() {
	return pid;
}
public void setPid(int pid) {
	this.pid = pid;
}
public String getPname() {
	return pname;
}
public void setPname(String pname) {
	this.pname = pname;
}
public int getQuantity() {
	return quantity;
}
public void setQuantity(int quantity) {
	this.quantity = quantity;
}
public double getPrice() {
	return price;
}
public void setPrice(double price) {
	this.price = price;
}
@Override
public String toString() {
	return  pid + "  " + pname + "  " + quantity + "   " + price ;
}

}
