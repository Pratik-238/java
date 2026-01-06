// Develop a simple Java application to demonstrate the usage of Spring IOC container and Dependency Injection (DI) features. 
//  -based configuration.  ropriate 
// attributes and methods. 
 
// object into the Employee class. 
 
// container and display its details along with the associated Address. 

Address.java 
 
 
public class Address {     private String street;     private String city;     private String state;     private String zipcode; 
 
    // Getters and Setters     public String getStreet() { return street; } 
    public void setStreet(String street) { this.street = street; } 
 
    public String getCity() { return city; }     public void setCity(String city) { this.city = city; } 
 
    public String getState() { return state; }     public void setState(String state) { this.state = state; } 
 
    public String getZipcode() { return zipcode; }     public void setZipcode(String zipcode) { this.zipcode = zipcode; } 
 
    @Override 
    public String toString() {         return street + ", " + city + ", " + state + " - " + zipcode;     } 
} 
Employee.java 
 
public class Employee {     private int id;     private String name; 
    private Address address; // This will be injected 
 
    // Getters and Setters     public int getId() { return id; }     public void setId(int id) { this.id = id; } 
 
    public String getName() { return name; }     public void setName(String name) { this.name = name; } 
 
    public Address getAddress() { return address; }     public void setAddress(Address address) { this.address = address; } 
 
    @Override     public String toString() {         return "Employee ID: " + id + "\nName: " + name + "\nAddress: " + address; 
    } 
} 
MainApp.java 
import org.springframework.context.ApplicationContext; import org.springframework.context.support.ClassPathXmlApplicationContext; 
 
public class MainApp { 
    public static void main(String[] args) { 
        // Load Spring IoC container 
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml"); 
 
        // Retrieve Employee bean 
        Employee emp = (Employee) context.getBean("employee"); 
 
        // Display Employee details 
        System.out.println(emp); 
    } 
}
