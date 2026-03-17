package Encapsulation;
// Write a Java program to create a class called Encapsulation.ElectronicsProduct with attributes
// for product ID, name, and price. Implement methods to apply a discount and calculate
// the final price. Create a subclass Encapsulation.WashingMachine that adds a warranty period attribute
// and a method to extend the warranty.


class ElectronicsProduct {
    int productId;
    String name;
    double price;

    ElectronicsProduct(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

//    ElectronicsProduct() {
//    }

    void applyDiscount(double percent){
        price = price - (price *percent / 100);
        }

    double calculateFinalPrice(){
        return price;
        }
    }

class WashingMachine extends ElectronicsProduct {

    int warrantyPeriod;

    WashingMachine(int productId, String name, double price, int warrantyPeriod) {
        super(productId, name, price);
//        this.productId = productId;
//        this.name = name;
//        this.price = price;
        this.warrantyPeriod = warrantyPeriod;
    }

    void extendPeriod(int years){
        warrantyPeriod += years;
    }
}

class Main1{
    public static void main(String[] args) {
        WashingMachine w = new WashingMachine(101,"Samsung",35000,5);

        w.applyDiscount(5);
        w.extendPeriod(1);

        System.out.println("Final Price :" + w.calculateFinalPrice());
        System.out.println("Warranty Period :"+ w.warrantyPeriod);
    }
}
