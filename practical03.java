// Create a class hierarchy for animals. Design a base class Animal with properties 
// like name and age. Then, create two subclasses: Dog and Cat. Each subclass should have a method sound() that returns the sound the animal makes. 

class Animal {
    String name;
    int age;
}

class Cat extends Animal {
    String sound() {
        System.out.println("cat : meowsss....");
        return ("meows");
    }
}

class Dog extends Animal {
    String sound() {
        System.out.println("Dog : barks....");
        return ("barks");
    }
}

public class practical03 {
    public static void main(String[] args) {
        Dog d = new Dog();
        System.out.println(d.sound());
        Cat c = new Cat();
        System.out.println(c.sound());
    }
}
