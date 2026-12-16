
import java.util.Scanner;

// Parent Class
class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        return price;
    }
}

// Child Class 1
class ElectronicProduct extends Product {
    int warrantyMonths;
    String brand;

    ElectronicProduct(int id, String name, double price,
                      int warrantyMonths, String brand) {

        super(id, name, price);

        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
    }

    double finalPrice() {
        // Parent gives the original price.
        // ElectronicProduct adds 18% GST.
        return super.finalPrice() * 1.18;
    }
}

// Child Class 2
class Smartphone extends ElectronicProduct {
    int ram;
    int storage;
    int battery;
    double exchangeDiscount;

    Smartphone(int id, String name, double price,
               int warrantyMonths, String brand,
               int ram, int storage, int battery,
               double exchangeDiscount) {

        super(id, name, price, warrantyMonths, brand);

        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
        this.exchangeDiscount = exchangeDiscount;
    }

    double finalPrice() {
        // Parent calculates original price.
        // ElectronicProduct adds 18% GST.
        // Smartphone subtracts exchange discount.
        return super.finalPrice() - exchangeDiscount;
    }

    void display() {
        System.out.println("\n--- Smartphone Details ---");
        System.out.println("Product ID: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println("Warranty: " + warrantyMonths + " months");
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
        System.out.println("Battery: " + battery + " mAh");
        System.out.println("Exchange Discount: " + exchangeDiscount);
        System.out.println("Final Price: " + finalPrice());
    }
}

// Main Class
public class OnlineShopping {
    public static void main(String[] args) {

        Smartphone s = new Smartphone(
            101, "Galaxy S24", 50000,
            12, "Samsung",
            8, 256, 5000,
            5000
        );

        s.display();
    }
}
