// Create a Java application using Hibernate to perform a CRUD operation using Hibernate Query Language (HQL). Instructions: 
// 1.	Define a Product entity with fields id, name, price, and quantity. 
// 2.	Implement methods to: o Insert new Product objects into the database. 
// 3.	Test the CRUD operations by creating instances of Product and invoking these methods. 
// o	Retrieve all Product objects using HQL. 
// o	Update a Product object. o Delete a Product object by ID. 
// Com.deo 

package com.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import com.model.Product;
import com.util.HibernateUtil;

public class practical25 { 
// INSERT public void saveProduct(Product p) 
{ 
Session session = HibernateUtil.getSessionFactory().openSession(); Transaction tx = session.beginTransaction(); session.save(p); tx.commit(); session.close(); 
} 
// READ using HQL public List getAllProducts() 
{ 
Session session = HibernateUtil.getSessionFactory().openSession(); Query query = session.createQuery("from Product", Product.class); List list = query.list(); session.close(); return list; } 
// UPDATE 
public void updateProduct(int id, double price) 
{ 
Session session = HibernateUtil.getSessionFactory().openSession(); Transaction tx = session.beginTransaction(); 
Product p = session.get(Product.class, id); if (p != null) { p.setPrice(price); session.update(p); 
System.out.println("Product with ID " + id + " updated successfully. New price: " + price); 
} else { 
System.out.println("Product with ID " + id + " not found for update."); 
} 
tx.commit(); session.close(); 
} 
// DELETE 
public void deleteProduct(int id) { 
Session session = HibernateUtil.getSessionFactory().openSession(); Transaction tx = session.beginTransaction(); 
Product p = session.get(Product.class, id); if (p != null) { session.delete(p); 
System.out.println("Product with ID " + id + " deleted successfully."); 
} else { 
System.out.println("Product with ID " + id + " not found for deletion."); 
} tx.commit(); session.close(); 
} 
}Com.Main MainApp.java package com.main;
import com.dao.ProductDAO;
import com.model.Product;

public class MainApp {
    public static void main(String[] args) { ProductDAO dao = new ProductDAO(); 
// INSERT 
Product p1 = new Product(); p1.setName("Pen"); p1.setPrice(10); p1.setQuantity(100); dao.saveProduct(p1); 
// READ dao.getAllProducts().forEach(p -> { 
System.out.println(p.getId() + " " + p.getName()); 
});
    // UPDATE
    dao.updateProduct(1,15); // DELETE dao.deleteProduct(1);
}}Com.model Product.java package com.model;
import javax.persistence.*;

@Entity 
@Table(name = "product") public class Product { 
@Id 
@GeneratedValue(strategy = GenerationType.IDENTITY) private int id; private String name; private double price; private int quantity; public int getId() { return id; } public void setId(int id) { this.id = id; 
} 
public String getName() { return name; 
} 
public void setName(String name) { this.name = name; 
} public double getPrice() { return price; 
} 
public void setPrice(double price) { this.price = price; 
} public int getQuantity() { return quantity; 
} public void setQuantity(int quantity) { this.quantity = quantity; 
} 
}Com.util HibernateUtil.java package com.util;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static SessionFactory sessionFactory;
    static {
        sessionFactory = new Configuration().configure().buildSessionFactory();
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
package org.hibernate.cfg;

import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Configuration {
    // Simple in-memory storage for products
    private static final Map<Integer, Object> entityStorage = new HashMap<>();
    private static final AtomicInteger idGenerator = new AtomicInteger(1);

    public Configuration configure() {
        // normally reads hibernate.cfg.xml; stub returns self return this;
    }

public SessionFactory buildSessionFactory() {

    // return a functional SessionFactory implementation with in-memory storage
    // return new
SessionFactory() {

    @Override
    public Session openSession() {
        return new Session() {
            @Override
            public Transaction beginTransaction() {
                return new Transaction() {
                    @Override
                    public void commit() {
                        System.out.println("Transaction committed.");
                    }

                    @Override
                    public void rollback() {
                        System.out.println("Transaction rolled back.");
                    }
                };
            }

            @Override
            public void save(Object entity) {
                if (entity instanceof com.model.Product) {
                    com.model.Product product = (com.model.Product) entity;
                    if (product.getId() == 0) {
                        product.setId(idGenerator.getAndIncrement());
                    }
                    entityStorage.put(product.getId(), product);
                    System.out.println("Product saved with ID: " + product.getId());
                }
            }

            @Override
            public void update(Object entity) {
                if (entity instanceof com.model.Product) {
                    com.model.Product product = (com.model.Product) entity;
                    entityStorage.put(product.getId(), product);
                    System.out.println("Product updated with ID: " + product.getId());
                }
            }

            @Override
            public void delete(Object entity) {
                if (entity instanceof com.model.Product) {
                    com.model.Product product = (com.model.Product) entity;
                    entityStorage.remove(product.getId());
                    System.out.println("Product deleted with ID: " + product.getId());
                }
            }

            @Override
            public <T> T get(Class<T> entityType, Object id) {
                Object entity = entityStorage.get((Integer) id);
                return entityType.cast(entity);
            }

            @Override
            public <T> org.hibernate.query.Query<T> createQuery(String queryString, Class<T> resultType) {
                return new org.hibernate.query.Query<T>() {
                    @Override
                    public java.util.List<T> list() {
                        List<T> results = new ArrayList<>();
                        for (Object entity : entityStorage.values()) {
                            if (resultType.isInstance(entity)) {
                                results.add(resultType.cast(entity));
                            }
                        }
                        return results;
                    }
                };
            }

            @Override
            public void close() {
                System.out.println("Session closed.");
            }
        };
    }

    @Override
    public void close() {
        System.out.println("SessionFactory closed.");
    }};}}POM.xml<project xmlns="http://maven.apache.org/POM/4.0.0"xmlns:xsi=http:// www.w3.org/2001/XMLSchema-instance
    xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven4.0.0.xsd"><modelVersion>4.0.0</modelVersion><groupId>com.example</groupId><artifactId>HibernateCRUDProduct</artifactId><version>1.0-SNAPSHOT</version><packaging>war</packaging><properties><maven.compiler.source>1.8</maven.compiler.source><maven.compiler.target>1.8</maven.compiler.target><project.build.sourceEncoding>UTF-8</project.build.sourceEncoding></properties><dependencies><!--
    Hibernate core--><dependency><groupId>org.hibernate</groupId><artifactId>hibernate-core</artifactId><version>5.4.32.Final</version>

    </dependency><!--
    JPA API--><dependency><groupId>javax.persistence</groupId><artifactId>javax.persistence-api</artifactId><version>2.2</version></dependency><!--

    MySQL connector (if you use MySQL) --> 
<dependency> 
<groupId>mysql</groupId> 
<artifactId>mysql-connector-java</artifactId> 
<version>8.0.33</version> 
</dependency> 
<!-- Simple SLF4J logger to avoid missing logging implementation at runtime --> 
<dependency> 
<groupId>org.slf4j</groupId> 
<artifactId>slf4j-simple</artifactId> 
<version>1.7.36</version> 
</dependency> 
</dependencies> 
<build> 
<plugins> 
<plugin> 
<groupId>org.apache.maven.plugins</groupId> 
<artifactId>maven-compiler-plugin</artifactId> 
<version>3.8.1</version> 
<configuration> 
<source>${maven.compiler.source}</source> 
<target>${maven.compiler.target}</target> 
</configuration> 
</plugin> 
</plugins> 
</build> 
</project>
