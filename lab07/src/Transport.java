class Taxi extends Transport{
    @Override
    void fare() {
        System.out.println("The Taxi fare is  250");
    }
}
class Train extends Transport{
    @Override
    void fare() {
        System.out.println("The train fare is 500");
    }
}
class Bus extends Transport{
    @Override
    void fare() {
        System.out.println("The Bus fare is 100");
    }
}

public class Transport {
    void fare(){
        System.out.println("Fare is calculated");
    }

    public static void main(String[] args){
        Transport Bu = new Bus();  // bu stands for bus object
        Transport Ta = new Taxi();  // ta stands for taxi object
        Transport Tr = new Train();  // tr stands for train object

        Bu.fare();
        Ta.fare();
        Tr.fare();

    }
}
