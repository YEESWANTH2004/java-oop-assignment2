package Encapsulation;
//Write a Java program to create a class called Library with a collection of books
// and methods to add and remove books.


import java.util.ArrayList;

public class Library {

    ArrayList<String> books = new ArrayList<>();

    void addBook(String book) {
        books.add(book);
        System.out.println(book + " added to library");
    }

    void removeBook(String book) {
        books.remove(book);
        System.out.println(book + " removed from library");
    }

    void displayBooks() {
        System.out.println("Books in library: " + books);
    }
}

class Main3 {
    public static void main(String[] args) {

        Library lib = new Library();

        lib.addBook("Java");
        lib.addBook("Python");
        lib.addBook("Data Structures and Algorithms");

        lib.displayBooks();

        lib.removeBook("Python");

        lib.displayBooks();
    }
}