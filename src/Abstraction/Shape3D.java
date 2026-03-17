// Write a Java program to create an abstract class Shape3D with abstract methods
//calculate Volume() and calculateSurfaceArea(). Create subclasses Sphere and Cube
// that extend the Shape3D class and implement the respective methods to calculate
// the volume and surface area of each shape.



package Abstraction;
abstract class Shape3D {

    abstract double calculateVolume();

    abstract double calculateSurfaceArea();
}

class Sphere extends Shape3D {

    double radius;

    Sphere(double radius) {
        this.radius = radius;
    }

    @Override
    double calculateVolume() {
        return (4.0 / 3) * Math.PI * radius * radius * radius;
    }

    @Override
    double calculateSurfaceArea() {
        return 4 * Math.PI * radius * radius;
    }
}

class Cube extends Shape3D {

    double side;

    Cube(double side) {
        this.side = side;
    }

    @Override
    double calculateVolume() {
        return side * side * side;
    }

    @Override
    double calculateSurfaceArea() {
        return 6 * side * side;
    }
}

class Main {
    public static void main(String[] args) {

        Shape3D s1 = new Sphere(3);
        Shape3D s2 = new Cube(4);

        System.out.println("Sphere Volume: " + s1.calculateVolume());
        System.out.println("Sphere Surface Area: " + s1.calculateSurfaceArea());

        System.out.println("Cube Volume: " + s2.calculateVolume());
        System.out.println("Cube Surface Area: " + s2.calculateSurfaceArea());
    }
}