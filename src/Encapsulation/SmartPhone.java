package Encapsulation;// Write a Java program to create a class called Smartphone with private instance
// variables brand, model, and storageCapacity. Provide public getter and setter methods
// to access and modify these variables. Add a method called increaseStorage() that takes an
// integer value and increases the storageCapacity by that value.



class SmartPhone {

    private String brand;
    private String model;
    private int storageCapacity;


    public String getBrand(){
        return brand;
    }

    public String getModel(){
        return model;
    }

    public int getStorageCapacity(){
        return storageCapacity;
    }

    public void setBrand(String brand){
        this.brand = brand;
    }

    public void setModel(String model){
        this.model = model;
    }

    public void setStorageCapacity(int storageCapacity){
        this.storageCapacity = storageCapacity;
    }

    public void increaseStorage(int newCapacity){
        storageCapacity = storageCapacity + newCapacity;
    }

}

class Main{
    public static void main(String[] args) {
        SmartPhone s = new SmartPhone();

        s.setBrand("Iphone");
        s.setModel("17 Pro Max");
        s.setStorageCapacity(512);

        s.increaseStorage(64);

        System.out.println("Brand :" + s.getBrand());
        System.out.println("Model :" + s.getModel());
        System.out.println("CapacityStorage :" + s.getStorageCapacity());
    }
}
