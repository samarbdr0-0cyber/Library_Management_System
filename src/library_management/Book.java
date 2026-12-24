/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library_management;

/**
 *
 * @author bebawy
 */
public class Book {
    private String bookID;
    private String ISBN;
    private String title;
    private String author;
    private int totalCopies;
    private int availableCopies;

    public Book(String bookID, String ISBN, String title,
            String author, int totalCopies, int availableCopies) {

        this.bookID = bookID;
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;

        if (totalCopies < 0 || availableCopies < 0
                || availableCopies > totalCopies) {
            throw new IllegalArgumentException("Invalid copy counts");
        }

        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
    }

    public String getBookID() {
        return bookID;
    }

    public String getISBN() {
        return ISBN;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setTotalCopies(int totalCopies) {

        int borrowedCopies = this.totalCopies - this.availableCopies;

        if (totalCopies >= borrowedCopies && totalCopies >= 0) {
            this.totalCopies = totalCopies;
        }
    }

    public void setAvailableCopies(int availableCopies) {

        if (availableCopies >= 0 && availableCopies <= totalCopies) {
            this.availableCopies = availableCopies;
        }
    }

    public void display() {

        System.out.println("Book ID: " + bookID);
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Total Copies: " + totalCopies);
        System.out.println("Available Copies: " + availableCopies);
    }
}
