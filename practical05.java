// Develop a class hierarchy for geometric shapes. Create a base class Shape with a  method area(). Then, implement two subclasses: Circle and Rectangle. Each subclass  should have a constructor to initialize its dimensions and override the area()  method to calculate the area of the shape.  

import java.util.Scanner;

class Shape {
    void area() {
        System.out.println("shape area.....");
    }
}

class Circle extends Shape {
    double pi = 3.14;
    double radius;

    Circle(double r) {
        this.radius = r;
    }

    void area() {
        System.out.println("area of circle : " + (pi * radius * radius));
    }
}

class Reactangle extends Shape {
    double length, breadth;

    Reactangle(double l, double b) {
        this.length = l;
        this.breadth = b;
    }

    void area() {
        System.out.println("area of reactangle : " + (length * breadth));
    }
}

public class practical05 {
    /**
     * @param args
     */
    public static void main(String[] args) { // TODO Auto-generated method stub
        Scanner s = new Scanner(System.in);
        System.out.println("enter shape : ");
        String shape = s.nextLine();
        if (shape.toLowerCase().equals("circle")) {
            System.out.println("value of radius : ");
            double radius = s.nextDouble();
            Circle c = new Circle(radius);
            c.area();
        } else if (shape.toLowerCase().equals("reactangle")) {
            System.out.println("value of length :- ");
            double l = s.nextInt();
            System.out.println("value of breadth :- ");
            double b = s.nextInt();
            Reactangle r = new Reactangle(l, b);
            r.area();
        } else {
            System.out.println("shape get wrong.....");
        }
    }
}
