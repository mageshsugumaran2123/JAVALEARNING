
class Book {

    int bookId;
    String title;
    double price;

    // Constructor 1
    Book(int bookId, String title) {
        this(bookId, title, 500.0);
    }

    // Constructor 2
    Book(int bookId, String title, double price) {

        this.bookId = bookId;
        this.title = title;
        this.price = price;
    }

    void display() {

        System.out.println(bookId + " - " + title);
    }
}

class Member {

    String name;

    Member(String name) {
        this.name = name;
    }

    // Borrow one book
    void borrow(Book book) {

        System.out.println(name + " borrowed: " + book.title);
    }

    // Borrow one book for specified days
    void borrow(Book book, int days) {

        System.out.println(name + " borrowed: "
                + book.title + " for " + days + " days");
    }

    // Borrow multiple books
    void borrow(Book... books) {

        System.out.println(name + " borrowed multiple books:");

        for (Book b : books) {
            System.out.println(b.title);
        }
    }

    // Fine based on days
    long calculateFine(int days) {

        return Math.max(0, days) * 500L;
    }

    // Fine based on milliseconds
    long calculateFine(long milliseconds) {

        long oneDay = 24L * 60 * 60 * 1000;

        long days = (milliseconds + oneDay - 1) / oneDay;

        return calculateFine(days > Integer.MAX_VALUE
                ? Integer.MAX_VALUE : (int) days);
    }

    // Fine for premium members
    long calculateFine(int days, boolean isPremiumMember) {

        long fine = calculateFine(days);

        return isPremiumMember ? fine / 2 : fine;
    }

    public static void main(String[] args) {

        Member m = new Member("Gokul");

        Book b1 = new Book(101, "Java");
        Book b2 = new Book(102, "Python", 600);
        Book b3 = new Book(103, "C Programming");

        // Overloaded borrow methods

        m.borrow(b1);

        m.borrow(b2, 10);

        m.borrow(b1, b2, b3);

        // Overloaded fine methods

        System.out.println("\nFine for 5 days: "
                + m.calculateFine(5));

        System.out.println("Fine for milliseconds: "
                + m.calculateFine(3L * 24 * 60 * 60 * 1000));

        System.out.println("Premium member fine: "
                + m.calculateFine(10, true));

        // Widening example
        short days = 4;

        System.out.println("Fine using short: "
                + m.calculateFine(days));

        // Varargs example
        m.borrow(b1, b2, b3);
    }
}