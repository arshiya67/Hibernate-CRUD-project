package com.skill.entity;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.skill.entity.Product;
import com.skill.util.HibernateUtil;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // 1️⃣ Insert Products
        Product p1 = new Product("Laptop", "Gaming Laptop", 75000, 10);
        Product p2 = new Product("Mouse", "Wireless Mouse", 800, 50);

        session.persist(p1);
        session.persist(p2);

        tx.commit();
        session.close();

        // 2️⃣ Retrieve Product by ID
        session = HibernateUtil.getSessionFactory().openSession();
        Product product = session.get(Product.class, 1);
        System.out.println("Retrieved: " + product.getName());

        // 3️⃣ Update Product
        Transaction tx2 = session.beginTransaction();
        product.setPrice(70000);
        product.setQuantity(8);
        session.merge(product);
        tx2.commit();

        // 4️⃣ Delete Product
        Transaction tx3 = session.beginTransaction();
        Product deleteProduct = session.get(Product.class, 2);
        session.remove(deleteProduct);
        tx3.commit();

        session.close();
    }
}
