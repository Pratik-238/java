// Develop a Spring MVC application to handle a simple "Hello World" 
// request response. Instructions: 
// 1.	Create a controller HelloController with a method sayHello() mapped to URL /hello. 
// 2.	Configure Spring MVC to handle this request and respond with a view displaying "Hello, World!". 
// 3.	Implement a simple JSP view hello.jsp that displays the greeting message. 
// 4.	Test the application by accessing http://localhost:8080/hello in web browser. HelloController.java package com.example.controller; 

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class practical24 {
    @RequestMapping("/hello")
    public String sayHello(Model model) {
        model.addAttribute("message", "Hello, World!");
        return "hello";
    }
}Spring-servlet.xml<?xml version="1.0"encoding="UTF-8"?><beans xmlns="http://www.springframework.org/schema/beans"xmlns:context="http://www.springframework.org/schema/context"xmlns:mvc="http://www.springframework.org/schema/mvc"xmlns:xsi=http:// www.w3.org/2001/XMLSchema-instance
// xsi:schemaLocation="
// http://www.springframework.org/schema/beans
// http://www.springframework.org/schema/beans/spring-beans.xsd
// http://www.springframework.org/schema/context
// http://www.springframework.org/schema/context/spring-context.xsd
http:// www.springframework.org/schema/mvc
     // http://www.springframework.org/schema/mvc/springmvc.xsd">
<mvc:annotation-driven/><context:component-scan base-package="com.example.controller"/><bean class="org.springframework.web.servlet.view.InternalResourceViewResolver"><
property name = "prefix"value="/WEB-INF/views/"/><property name="suffix"value=".jsp"/></bean></beans>

web.xml<?xml version="1.0"encoding="UTF-8"?><web-app xmlns="http://xmlns.jcp.org/xml/ns/javaee"xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"xsi:schemaLocation=" http://xmlns.jcp.org/xml/ns/javaee http://xmlns.jcp.org/xml/ns/javaee/web-app_3_1.xsd"version="3.1"><servlet><servlet-name>spring</servlet-name><servlet-class>org.springframework.web.servlet.DispatcherServlet</servlet-class><load-on-startup>1</load-on-startup></servlet><servlet-mapping><servlet-name>spring</servlet-name><url-pattern>/</url-pattern></servlet-mapping></web-app
>
