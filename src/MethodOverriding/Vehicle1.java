//Write a Java program to create a class called Vehicle with a method called drive().
// Create a subclass called Car that overrides the drive() method to print "Repairing a car."


package MethodOverriding;
class Vehicle1 {

    void drive() {
        System.out.println("Vehicle is driving");
    }
}

class Car1 extends Vehicle1 {

    @Override
    void drive() {
        System.out.println("Repairing a car.");
    }
}

class Main9 {
    public static void main(String[] args) {

        Vehicle1 v = new Car1();
        v.drive();
    }
}