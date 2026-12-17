class Book {

    String isbn;
    String title;
    String author;

    static int count = 0;

    static {

        System.out.println("Library System Ready");
    }

    Book(String isbn, String title, String author) {

        this.isbn = isbn;
        this.title = title;
        this.author = author;

        count++;
    }

    void display() {

        System.out.println(
            isbn + " " +
            title + " " +
            author
        );
    }

    static int getCount() {

        return count;
    }

    public static void main(String[] args) {

        System.out.println(
            "Initial Books: " + Book.getCount()
        );

        Book b1 = new Book("101", "Java", "James");
        Book b2 = new Book("102", "Python", "David");
        Book b3 = new Book("103", "SQL", "Robert");

        b1.display();
        b2.display();
        b3.display();

        System.out.println(
            "Total Books: " + Book.getCount()
        );
    }
}