/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library_management;

/**
 *
 * @author bebawy
 */
public class BookCatalog {
    private SinglyLinkedList<Book> books;

    public BookCatalog() {
        books = new SinglyLinkedList<>();
    }

    // Add a book after checking duplicate ID and ISBN
    public boolean addBook(Book b) {

        if (b == null) {
            return false;
        }

        if (findBook(b.getBookID()) != null) {
            System.out.println("Book ID already exists.");
            return false;
        }

        if (findBookByISBN(b.getISBN()) != null) {
            System.out.println("ISBN already exists.");
            return false;
        }

        books.addLast(b);
        return true;
    }

    // Search for a book by Book ID
    public Book findBook(String id) {

        if (id == null) {
            return null;
        }

        for (int i = 0; i < books.size(); i++) {

            Book b = books.get(i);

            if (b.getBookID().equals(id)) {
                return b;
            }
        }

        return null;
    }

    // Search for a book by ISBN
    public Book findBookByISBN(String isbn) {

        if (isbn == null) {
            return null;
        }

        for (int i = 0; i < books.size(); i++) {

            Book b = books.get(i);

            if (b.getISBN().equals(isbn)) {
                return b;
            }
        }

        return null;
    }

    // Update book information
    public boolean updateBook(String id, String title, String author) {

        Book b = findBook(id);

        if (b == null) {
            return false;
        }

        b.setTitle(title);
        b.setAuthor(author);

        return true;
    }

    // Remove a book by Book ID
    public boolean removeBook(String id) {

        Book b = findBook(id);

        if (b == null) {
            return false;
        }

        // Active borrowing and waiting-list checks
        // must be connected with CirculationManager.

        books.remove(b);
        return true;
    }

    // Display all books
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (int i = 0; i < books.size(); i++) {
            books.get(i).display();
            System.out.println("--------------------");
        }
    }

    // Return the books list
    public SinglyLinkedList<Book> getBooks() {
        return books;
    }
    
}
