package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Insert data
        dao.saveProduct(new Product("Laptop","Electronics",75000,5));
        dao.saveProduct(new Product("Mouse","Electronics",1500,20));
        dao.saveProduct(new Product("Chair","Furniture",3500,10));

        System.out.println("----- All Products -----");
        dao.getAllProducts();

        System.out.println("----- Electronics Products -----");
        dao.getProductsByCategory("Electronics");

        System.out.println("----- Products Above 5000 -----");
        dao.getProductsAbovePrice(5000);
    }
}