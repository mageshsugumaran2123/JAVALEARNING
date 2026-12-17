class ShoppingCart {

    String customerName;

    int cartCount = 0;

    static int totalProducts = 0;

    ShoppingCart(String customerName) {

        this.customerName = customerName;
    }
    
    void addProduct(int quantity) {

        if (quantity > 0) {

            cartCount += quantity;

            totalProducts += quantity;
        }
    }

    void display() {

        System.out.println(
            customerName + " Cart: " + cartCount
        );
    }

    static void displayTotal() {

        System.out.println(
            "Total Products: " + totalProducts
        );
    }

    public static void main(String[] args) {

        ShoppingCart c1 = new ShoppingCart("Magesh");
        ShoppingCart c2 = new ShoppingCart("Arun");
        ShoppingCart c3 = new ShoppingCart("Rahul");

        c1.addProduct(3);
        c2.addProduct(2);
        c3.addProduct(4);

        c1.display();
        c2.display();
        c3.display();

        ShoppingCart.displayTotal();
    }
}