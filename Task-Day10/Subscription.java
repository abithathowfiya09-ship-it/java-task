class Subscription {

    String name;
    int days;
    String plan;
    double amount;

    
    Subscription(String name) {
        this.name = name;
        days = 7;
        amount = 7 * 100;
    }

    
    Subscription(String name, int days) {
        this.name = name;
        this.days = days;
        amount = days * 90;
    }

    
    Subscription(String name, int days, String plan) {
        this.name = name;
        this.days = days;
        this.plan = plan;

        if (plan.equalsIgnoreCase("Basic")) {
            amount = days * 80;
        } else if (plan.equalsIgnoreCase("Premium")) {
            amount = days * 120;
        }

        if (days > 15) {
            amount = amount - (amount * 10 / 100);
        }
    }

    void display() {
        System.out.println(name + ": " + (int)amount);
    }

    public static void main(String[] args) {

        Subscription s1 = new Subscription("Arun");
        Subscription s2 = new Subscription("Meera", 10);
        Subscription s3 = new Subscription("Ravi", 20, "Premium");

        s1.display();
        s2.display();
        s3.display();

        double highest = s1.amount;
        String highestName = s1.name;

        if (s2.amount > highest) {
            highest = s2.amount;
            highestName = s2.name;
        }

        if (s3.amount > highest) {
            highest = s3.amount;
            highestName = s3.name;
        }

        System.out.println("\nHighest Payer: " + highestName);
    }
}