


import java.util.ArrayList;

class Book {
    String isbn;
    String title;
    String author;
    double price;

    Book(String isbn, String title, String author, double price) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void display() {
        System.out.println(isbn + " " + title + " " + author + " " + price);
    }
}

public class S2p4 {
    public static void main(String[] args) {

        ArrayList<Book> books = new ArrayList<>();

        // Add books
        books.add(new Book("B101", "Java", "James", 500));
        books.add(new Book("B102", "Python", "Guido", 600));
        books.add(new Book("B103", "HTML", "John", 400));

        // Search book
        String searchISBN = "B102";
        boolean found = false;

        for (Book b : books) {
            if (b.isbn.equals(searchISBN)) {
                System.out.println("Book Found:");
                b.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Book not found");
        }

        // Remove book
        String removeISBN = "B101";

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).isbn.equals(removeISBN)) {
                books.remove(i);
                break;
            }
        }

        // Display remaining books
        System.out.println("Remaining Books:");

        for (Book b : books) {
            b.display();
        }
    }
}

