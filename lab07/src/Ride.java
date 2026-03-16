class LuxuryRide extends Ride{

    final int LRPK = 100;  // Luxury ride rate per kilometer
    double LuxuryCharges;
    @Override
    void calculateFare(double distance) {
        LuxuryCharges = distance * LRPK;
        System.out.println("The Delivery Charges of fast food is:"+LuxuryCharges);
    }
}
class CarRide extends Ride{

    final int CRPK = 50;  // Car ride rate per kilometer
    double CarCharges;
    @Override
    void calculateFare(double distance) {
        CarCharges = distance * CRPK;
        System.out.println("The Delivery Charges of fast food is:"+CarCharges);
    }
}
class BikeRide extends Ride{

    final int BRPK = 20;  // Bike ride rate per kilometer
    double BikeCharges;
    @Override
    void calculateFare(double distance) {
        BikeCharges = distance * BRPK;
        System.out.println("The Delivery Charges of fast food is:"+BikeCharges);
    }
}
public class Ride {

    void calculateFare(double distance){

    }
    public static void main(String[] args){
        Ride BR = new BikeRide();   // BR stands for Bike ride
        Ride CR = new CarRide();  // Cr stands for car ride
        Ride LR = new LuxuryRide();  // LR stands for Luxury ride

        BR.calculateFare(40);
        CR.calculateFare(23);
        LR.calculateFare(70);
    }
}
