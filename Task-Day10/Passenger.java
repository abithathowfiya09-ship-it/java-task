class Passenger {

    String name;
    double weight;
    String travelClass;
    Passenger(String name) {
        this.name = name;
        weight = 15;
        travelClass = "Economy";
    }

    Passenger(String name, double weight) {
        this.name = name;
        this.weight = weight;
        travelClass = "Economy";
    }

   Passenger(String name, double weight, String travelClass) {
        this.name = name;
        this.weight = weight;
        this.travelClass = travelClass;
    }

    void calculateFee() {

        double fee = 0;

        if (travelClass.equalsIgnoreCase("Economy")) {

            if (weight > 15) {
                fee = (weight - 15) * 200;
            }

        } else if (travelClass.equalsIgnoreCase("Business")) {

            if (weight > 25) {
                fee = (weight - 25) * 100;
            }
        }

        System.out.println(name + ": " + (int)fee);
    }

    public static void main(String[] args) {

        Passenger p1 = new Passenger("Arun");
        Passenger p2 = new Passenger("Meera", 20);
        Passenger p3 = new Passenger("Ravi", 30, "Business");

        p1.calculateFee();
        p2.calculateFee();
        p3.calculateFee();
    }
}