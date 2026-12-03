
class Report {

    String title;
    String author;
    int pages;
    String format;
    String colour;

    // Approach 1: Telescoping Constructors

    Report(String title) {
        this(title, "Unknown");
    }

    Report(String title, String author) {
        this(title, author, 1);
    }

    Report(String title, String author, int pages) {
        this(title, author, pages, "PDF");
    }

    Report(String title, String author, int pages, String format) {
        this(title, author, pages, format, "Black");
    }

    Report(String title, String author, int pages,
           String format, String colour) {

        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }

    // Approach 2: Static Factory Methods

    static Report quick(String title) {

        return new Report(title);
    }

    static Report full(String title, String author, int pages) {

        return new Report(title, author, pages);
    }

    // Approach 3: Builder Pattern

    static class Builder {

        String title;
        String author = "Unknown";
        int pages = 1;
        String format = "PDF";
        String colour = "Black";

        Builder(String title) {
            this.title = title;
        }

        Builder author(String author) {
            this.author = author;
            return this;
        }

        Builder pages(int pages) {
            this.pages = pages;
            return this;
        }

        Builder format(String format) {
            this.format = format;
            return this;
        }

        Builder colour(String colour) {
            this.colour = colour;
            return this;
        }

        Report build() {
            return new Report(title, author, pages, format, colour);
        }
    }

    void display() {

        System.out.println("\nTitle: " + title);
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
        System.out.println("Format: " + format);
        System.out.println("Colour: " + colour);
    }

    public static void main(String[] args) {

        // 1. Telescoping constructor
        Report r1 = new Report(
                "Java Report", "Gokul", 20, "PDF", "Blue");

        // 2. Factory method
        Report r2 = Report.full("Java Report", "Gokul", 20);

        // 3. Builder pattern
        Report r3 = new Report.Builder("Java Report")
                .author("Gokul")
                .pages(20)
                .format("PDF")
                .colour("Blue")
                .build();

        System.out.println("Telescoping Constructor:");
        r1.display();

        System.out.println("\nFactory Method:");
        r2.display();

        System.out.println("\nBuilder Pattern:");
        r3.display();
    }
}

