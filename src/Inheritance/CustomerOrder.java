// 1. Write a Java program to create a class called CustomerOrder
// with attributes for order ID, customer name, and order date. Create a subclass OnlineOrder
// that adds attributes for delivery address and tracking number.
// Implement methods to calculate delivery time based on the address and update
// the tracking status.


package Inheritance;

class CustomerOrder {
    int orderId;
    String customerName;
    String orderDate;

    CustomerOrder(int orderId, String customerName, String orderDate){
        this.orderId = orderId;
        this.customerName = customerName;
        this.orderDate = orderDate;

    }

    void displayOrder(){
        System.out.println("OrderID:" + orderId);
        System.out.println("CustomerName:" + customerName);
        System.out.println("OrderDate:" + orderDate);
    }

}

class OnlineOrder extends CustomerOrder{
    String deliveryAddress;
    String trackingNumber;

    OnlineOrder(int orderId, String customerName, String orderDate,String deliveryAddress,String trackingNumber){
        super(orderId,customerName,orderDate);

        this.deliveryAddress = deliveryAddress;
        this.trackingNumber = trackingNumber;
    }

    void calculateDeliveryTime(int distance) {
        if (distance <= 50) {
            System.out.println("Delivery : 1 day");
        } else if (distance <=250) {
            System.out.println("Delivery : 3 days");
        }
        else{
            System.out.println("Delivery : 5 days");
        }
    }

    void updateStatus(String status){
        System.out.println("Tracking Status :" + status);
    }

    void displayOnlineOrder(){
        displayOrder();
        System.out.println("Delivery address :" + deliveryAddress);
        System.out.println("Tracking Number :" + trackingNumber);
    }
}

class Main4{
    public static void main(String[] args) {
        OnlineOrder order = new OnlineOrder(1001,"Yeeswanth","15-03-2026","Coimbatore","ABC1001");

        order.displayOnlineOrder();
        order.calculateDeliveryTime(200);
        order.updateStatus("Out for delivery");

    }
}
