// Class Book with constructor, overloaded search methods and a static member
class Book {
    int bookId;
    String title;
    String author;
    double price;

    // Static variable shared by all objects (counts the books created)
    static int totalBooks = 0;

    // Constructor to initialize members
    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++;
    }

    // Display the details of a book
    void display() {
        System.out.println("Book ID : " + bookId);
        System.out.println("Title   : " + title);
        System.out.println("Author  : " + author);
        System.out.println("Price   : Rs. " + price);
    }

    // Method overloading: search by book ID
    boolean search(int id) {
        return bookId == id;
    }

    // Method overloading: search by title
    boolean search(String name) {
        return title.equalsIgnoreCase(name);
    }

    // Object passed as argument and returned from the method
    Book costlier(Book other) {
        if (this.price > other.price) {
            return this;
        }
        return other;
    }

    // Static method to display the number of objects created
    static void showTotalBooks() {
        System.out.println("Total Books Created : " + totalBooks);
    }
}

public class BookDetails {
    public static void main(String[] args) {
        Book b1 = new Book(101, "Java", "James Gosling", 500);
        Book b2 = new Book(102, "Python", "Guido van Rossum", 700);
        Book b3 = new Book(103, "C Programming", "Dennis Ritchie", 400);

        System.out.println("--- Book Details ---");
        b1.display();
        System.out.println();
        b2.display();
        System.out.println();
        b3.display();

        System.out.println("\n--- Search by Book ID (102) ---");
        if (b2.search(102)) {
            System.out.println("Book Found: " + b2.title);
        }

        System.out.println("\n--- Search by Title (c programming) ---");
        if (b3.search("c programming")) {
            System.out.println("Book Found: " + b3.title);
        }

        System.out.println("\n--- Costlier of Java and Python ---");
        Book costly = b1.costlier(b2);
        costly.display();

        System.out.println();
        Book.showTotalBooks();
    }
}
