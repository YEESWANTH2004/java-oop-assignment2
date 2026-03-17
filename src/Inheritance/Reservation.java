//  Write a Java program to create a class called Reservation with attributes
//  for reservation ID, customer name, and date. Create subclasses ResortReservation
//  and RailwayReservation that add specific attributes like room number for resorts
//  and seat number for trains. Implement methods to check reservation status and modify
//  reservation details.




package Inheritance;

public class Reservation {

    int reservationId;
    String customerName;
    String date;

    Reservation(int reservationId, String customerName, String date){
        this.reservationId = reservationId;
        this.customerName = customerName;
        this.date = date;
    }

    void checkReservationStatus(){
        System.out.println("Reservation successfully done");
    }

    void modifyReservation(String newDate){
        date = newDate;
        System.out.println("Updated Reservation date: " + date);
    }

}

class ResortReservation extends Reservation{

    int roomNumber;

    ResortReservation(int reservationId, String customerName, String date, int roomNumber){
        super(reservationId, customerName, date);
        this.roomNumber = roomNumber;
    }

    void displayResortInfo(){
        System.out.println("Reservation ID :"+ reservationId);
        System.out.println("Customer Name :"+ customerName);
        System.out.println("Date :"+ date);
        System.out.println("Room Number :" + roomNumber);
    }
}

class RailwayReservation extends Reservation{
    int seatNumber;

    RailwayReservation(int reservationId, String customerName, String date, int seatNumber){
        super(reservationId, customerName, date);
        this.seatNumber = seatNumber;
    }

    void displayRailwayInfo(){
        System.out.println("Reservation ID :"+ reservationId);
        System.out.println("Customer Name :"+ customerName);
        System.out.println("Date :"+ date);
        System.out.println("Train seat Number :" + seatNumber);
    }
}

class Main5{
    public static void main(String[] args) {
        ResortReservation resort = new ResortReservation(101, "Karnan", "15-03-2026", 504);
        resort.displayResortInfo();
        resort.checkReservationStatus();
        resort.modifyReservation("18-03-2026");

        System.out.println();

        RailwayReservation train = new RailwayReservation(306, "Yeeswanth", "20-03-2026", 12);
        train.displayRailwayInfo();
        train.checkReservationStatus();
        train.modifyReservation("22-03-2026");
    }
}