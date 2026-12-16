
import java.util.*;

// Parent Class
class LibraryItem {
    int id;
    String title;
    int year;

    static int count = 0;

    // Full constructor
    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    // Placeholder constructor
    LibraryItem(int id, String title) {
        this(id, title, 0);
    }

    // Copy constructor
    LibraryItem(LibraryItem item) {
        this(item.id, item.title, item.year);
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    double lateFee(int days) {
        return 0;
    }
}

// Child Class 1
class Book extends LibraryItem {
    String author;
    int pages;

    // Full constructor
    Book(int id, String title, int year,
         String author, int pages) {

        super(id, title, year);

        this.author = author;
        this.pages = pages;
    }

    // Placeholder constructor
    Book(int id, String title) {
        super(id, title);
        this.author = "Unknown";
        this.pages = 0;
    }

    // Copy constructor
    Book(Book b) {
        super(b);
        this.author = b.author;
        this.pages = b.pages;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }

    double lateFee(int days) {
        return days * 2;
    }
}

// Multilevel Child Class
class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean isRestricted) {

        super(id, title, year, author, pages);

        this.edition = edition;
        this.isRestricted = isRestricted;
    }

    // Copy constructor
    ReferenceBook(ReferenceBook r) {
        super(r);
        this.edition = r.edition;
        this.isRestricted = r.isRestricted;
    }

    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }

    double lateFee(int days) {
        return 0;
    }
}

// Child Class 2
class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    // Full constructor
    Magazine(int id, String title, int year,
             int issueNumber, String publisher) {

        super(id, title, year);

        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    // Placeholder constructor
    Magazine(int id, String title) {
        super(id, title);
        this.issueNumber = 0;
        this.publisher = "Unknown";
    }

    // Copy constructor
    Magazine(Magazine m) {
        super(m);
        this.issueNumber = m.issueNumber;
        this.publisher = m.publisher;
    }

    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }

    double lateFee(int days) {
        return days * 1;
    }
}

// Main Class
public class Library {
    public static void main(String[] args) {

        // Full details
        Book b1 = new Book(
            101, "Java Programming", 2024,
            "James Gosling", 500
        );

        // Quick placeholder
        Magazine m1 = new Magazine(
            102, "Science Today"
        );

        // Duplicate an existing book
        Book b2 = new Book(b1);

        // Reference book
        ReferenceBook r1 = new ReferenceBook(
            103, "Java Reference Guide", 2025,
            "Herbert Schildt", 700,
            3, true
        );

        // Mixed collection
        ArrayList<LibraryItem> items = new ArrayList<>();

        items.add(b1);
        items.add(m1);
        items.add(b2);
        items.add(r1);

        int days = 5;

        System.out.println("===== LIBRARY REPORT =====");

        for (LibraryItem item : items) {

            System.out.println("\n----------------------");

            item.display();

            if (item instanceof ReferenceBook &&
                ((ReferenceBook)item).isRestricted) {

                System.out.println("Borrowing: Not Allowed");
                System.out.println("Late Fee: Not Applicable");
            }
            else {
                System.out.println("Late Fee for " + days +
                                   " days: Rs. " +
                                   item.lateFee(days));
            }
        }

        System.out.println("\nTotal Library Items Created: " +
                           LibraryItem.count);
    }
}
