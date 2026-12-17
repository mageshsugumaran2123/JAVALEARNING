class Consumer {

    int consumerNumber;
    int units;

    static double rate = 5.50;

    Consumer(int consumerNumber, int units) {

        this.consumerNumber = consumerNumber;
        this.units = units;
    }

    static void changeRate(double newRate) {

        rate = newRate;
    }

    static double calculateBill(int units) {

        return units * rate;
    }

    void display() {

        System.out.println(
            "Consumer: " + consumerNumber +
            " Units: " + units +
            " Bill: " + calculateBill(units)
        );
    }

    public static void main(String[] args) {

        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);

        System.out.println("Before Rate Change");

        c1.display();
        c2.display();

        Consumer.changeRate(7.0);

        System.out.println("After Rate Change");

        c1.display();
        c2.display();

        System.out.println(
            "Bill for 50 units: " +
            Consumer.calculateBill(50)
        );
    }
}