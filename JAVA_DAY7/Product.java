class Product {

    int productId;
    String name;
    double price;

    static double taxPercentage;

    static {

        taxPercentage = 18.0;

        System.out.println("Inventory System Ready");
    }

    Product(int productId, String name, double price) {

        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    static void changeTax(double newTax) {

        taxPercentage = newTax;
    }

    static double calculateFinalPrice(double price) {

        double tax = price * taxPercentage / 100;

        return price + tax;
    }

    void display() {

        System.out.printf(
            "%d %s Final Price: %.2f%n",
            productId,
            name,
            calculateFinalPrice(price)
        );
    }

    public static void main(String[] args) {

        Product p1 = new Product(101, "T-Shirt", 349);
        Product p2 = new Product(102, "Shirt", 500);
        Product p3 = new Product(103, "Hoodie", 1000);

        System.out.println("Before Tax Change");

        p1.display();
        p2.display();
        p3.display();

        Product.changeTax(12);

        System.out.println("After Tax Change");

        p1.display();
        p2.display();
        p3.display();

        System.out.printf(
            "Final Price for 200: %.2f%n",
            Product.calculateFinalPrice(200)
        );
    }
}