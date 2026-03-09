package com.inventory.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class ProductDAO {

    // Insert Product
    public void saveProduct(Product product) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.save(product);
            tx.commit();

            System.out.println("Product inserted successfully");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // Fetch All Products using Criteria
    public void getAllProducts() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        CriteriaBuilder cb = session.getCriteriaBuilder();
        CriteriaQuery<Product> cq = cb.createQuery(Product.class);

        Root<Product> root = cq.from(Product.class);

        cq.select(root);

        List<Product> products = session.createQuery(cq).getResultList();

        for (Product p : products) {
            System.out.println(p);
        }
    }

    // Fetch products by category
    public void getProductsByCategory(String category) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        CriteriaBuilder cb = session.getCriteriaBuilder();
        CriteriaQuery<Product> cq = cb.createQuery(Product.class);

        Root<Product> root = cq.from(Product.class);

        cq.select(root).where(cb.equal(root.get("category"), category));

        List<Product> products = session.createQuery(cq).getResultList();

        for (Product p : products) {
            System.out.println(p);
        }
    }

    // Price greater than condition
    public void getProductsAbovePrice(double price) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        CriteriaBuilder cb = session.getCriteriaBuilder();
        CriteriaQuery<Product> cq = cb.createQuery(Product.class);

        Root<Product> root = cq.from(Product.class);

        cq.select(root).where(cb.greaterThan(root.get("price"), price));

        List<Product> products = session.createQuery(cq).getResultList();

        for (Product p : products) {
            System.out.println(p);
        }
    }
}