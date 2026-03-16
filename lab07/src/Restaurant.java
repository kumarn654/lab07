

class CafeRestaurant extends Restaurant{
    final int CRPK = 10; // cafe rate per kilometer
    double CDeliveryCharges;
    @Override
    void calculateDeliveryFee(double distance) {
        CDeliveryCharges = distance * CRPK;
        System.out.println("The Delivery Charges of Cafe restaurant is:"+CDeliveryCharges);
    }
}
class FineDiningRestaurant extends Restaurant{
    final int DRPK = 30; // dinning rate per kilometer

    double DDeliveryCharges;
    @Override
    void calculateDeliveryFee(double distance) {
        DDeliveryCharges = distance * DRPK;
        System.out.println("The Delivery Charges of dining restaurant is:"+DDeliveryCharges);
    }
}
class FastFoodRestaurant extends Restaurant{

    final int FRPK = 20;  // fast rate per kilometer
    double FDeliveryCharges;
    @Override
    void calculateDeliveryFee(double distance) {
        FDeliveryCharges = distance * FRPK;
        System.out.println("The Delivery Charges of fast food is:"+FDeliveryCharges);
    }
}



public class Restaurant {

    void calculateDeliveryFee(double distance){

    }
    public static void main(String[] args){
        Restaurant FF = new FastFoodRestaurant();   // ff stands for fast food
        Restaurant DR = new FineDiningRestaurant();  // dr stands for dinning
        Restaurant CR = new CafeRestaurant();  // Cr stands for cafe restaurant

        FF.calculateDeliveryFee(40);
        DR.calculateDeliveryFee(23);
        CR.calculateDeliveryFee(20);
    }

}
