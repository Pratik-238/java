// Create a Java application using Hibernate to perform CRUD operations on a 
// Student entity. 
// Instructions: 
// 1.	Define a Student entity with fields id, name, email, and age. 
// 2.	Configure Hibernate to connect to a database (MySQL or H2). 
// 3.	Implement methods to perform CRUD operations: 
// 4.	Test the CRUD operations by creating instances of Student and invoking these methods o createStudent(Student student) o readStudent(int studentId) o updateStudent(Student student) o deleteStudent(int studentId) 

Student.java package com.example.entity;

import javax.persistence.*;

@Entity
@Table(name = "student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String email;
    private int age; // Constructors public Student() {}

    public Student(String name, String email, int age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }
    // Getters and Setters public int getId() { return id; } public void setId(int
    // id) { this.id = id; } public String getName() { return name; } public void
    // setName(String name) { this.name = name; } public String getEmail() { return
    // email; } public void setEmail(String email) { this.email = email; } public
    // int getAge() { return age; } public void setAge(int age) { this.age = age; }
}hibernate.cfg.xml<?xml version="1.0"encoding="utf-8"?><!DOCTYPE hibernate-configuration PUBLIC"-//Hibernate/Hibernate Configuration DTD 3.0//EN""http://hibernate.sourceforge.net/hibernate-configuration-3.0.dtd"><hibernate-configuration><session-factory><!--
Database Connection--><property name="hibernate.connection.driver_class"> com.mysql.cj.jdbc.Driver 
</property><property name="hibernate.connection.url"> jdbc:mysql:// localhost:3306/studentdb
</property><property name="hibernate.connection.username">root</property><property name="hibernate.connection.password">root</property> 
<!--
Hibernate Properties--><property name="hibernate.dialect"> org.hibernate.dialect.MySQL8Dialect 
</property><property name="hibernate.show_sql">true</property><property name="hibernate.hbm2ddl.auto">update</property> 
<!--
Mapping Class--><mapping class="com.example.entity.Student"/></session-factory></hibernate-configuration>

HibernateUtil.java package com.example.util
;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil { 
private static final SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory(); public static SessionFactory getSessionFactory() { return sessionFactory; 
} 
}StudentDAO.java package com.example.dao;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.example.entity.Student;
import com.example.util.HibernateUtil;

public class StudentDAO { 
// Create 
public void createStudent(Student student) { 
Session session = HibernateUtil.getSessionFactory().openSession(); Transaction tx = session.beginTransaction(); session.save(student); tx.commit(); session.close(); 
System.out.println("Student inserted successfully"); 
} // Read 
public Student readStudent(int studentId) { 
Session session = HibernateUtil.getSessionFactory().openSession(); Student student = session.get(Student.class, studentId); session.close(); return student; } // Update 
public void updateStudent(Student student) { 
Session session = HibernateUtil.getSessionFactory().openSession(); Transaction tx = session.beginTransaction(); session.update(student); tx.commit(); session.close(); 
System.out.println("Student updated successfully"); 
} // Delete 
public void deleteStudent(int studentId) { 
Session session = HibernateUtil.getSessionFactory().openSession(); 
Transaction tx = session.beginTransaction(); Student student = session.get(Student.class, studentId); if (student != null) { session.delete(student); 
} tx.commit(); session.close(); 
System.out.println("Student deleted successfully"); 
} 
}Mainapp.java
package com.example.main;

import com.example.dao.StudentDAO;
import com.example.entity.Student;

public class MainApp {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        // CREATE
        Student s1 = new Student("Mahesh kapoor", "mahesh@gmail.com", 22);
        dao.createStudent(s1);
        // READ
        Student student = dao.readStudent(1);
        System.out.println(student.getName() + " " + student.getEmail());
        // UPDATE
        student.setAge(23);
        dao.updateStudent(student); // DELETE dao.deleteStudent(1);
    }
}

// Output :
// Hibernate: insert into student ...
// Student inserted successfully Hibernate: select ...
// Mahesh kapoor mahesh@gmail.com
// Hibernate: update student ...
// Student updated successfully
// Hibernate: delete from student ...
// Student deleted successfully
