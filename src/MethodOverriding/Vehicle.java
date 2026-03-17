//  Write a Java program to create a base class Vehicle with methods startEngine() and stopEngine().
//  Create two subclasses, Car and Motorcycle. Override the startEngine() and
//stopEngine() methods in each subclass to start and stop the engines differently.





package MethodOverriding;

public class Vehicle {
    void startEngine(){
        System.out.println("Vehicle engine started");
    }
    void stopEngine(){
        System.out.println("Vehicle engine stopped");
    }
}

class Car extends Vehicle{
    void startEngine(){
        System.out.println("Car engine started");
    }
    void stopEngine(){
        System.out.println("Car engine stopped");
    }
}

class Bike extends Vehicle{
    void startEngine(){
        System.out.println("Bike engine started");
    }
    void stopEngine(){
        System.out.println("Bike engine stopped");
    }
}

class Main7 {
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        v.startEngine();
        v.stopEngine();

        v1.startEngine();
        v1.stopEngine();

        v2.startEngine();
        v2.stopEngine();
    }
}