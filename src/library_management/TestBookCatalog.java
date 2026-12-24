/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library_management;

/**
 *
 * @author bebawy
 */
public class TestBookCatalog {
    public static void main(String[] args) {

        BookCatalog catalog = new BookCatalog();

        Book b1 = new Book("B101", "1111", "Java Basics", "Ahmed", 5, 5);

        Book b2 = new Book("B102", "2222", "Data Structures", "Mohammed", 3, 3);

        System.out.println("Add Book 1: " + catalog.addBook(b1));
        System.out.println("Add Book 2: " + catalog.addBook(b2));

        Book b3 = new Book("B101", "3333", "Programming", "Ali", 2, 2);

        System.out.println("Add duplicate ID: " + catalog.addBook(b3));

        Book b4 = new Book("B104", "1111", "Algorithms", "Sara", 4, 4);

        System.out.println("Add duplicate ISBN: " + catalog.addBook(b4));

        System.out.println("\nAll Books:");
        catalog.displayBooks();

        System.out.println("Find B101: " + (catalog.findBook("B101") != null));

        System.out.println("Find B999: " + (catalog.findBook("B999") != null));

        System.out.println("Find ISBN 2222: " + (catalog.findBookByISBN("2222") != null));

        System.out.println("Update B101: " + catalog.updateBook("B101", "Java Advanced", "Ahmed"));

        System.out.println("Remove B102: " + catalog.removeBook("B102"));

        System.out.println("\nBooks After Update and Remove:");
        catalog.displayBooks();
    }
}
