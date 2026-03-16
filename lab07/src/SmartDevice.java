class SmartAc extends SmartDevice{
    @Override
    void turnOn() {
        System.out.println("Ac On");
    }
}

class SmartFan extends SmartDevice{
    @Override
    void turnOn() {
        System.out.println("Fans On");
    }
}
class SmartLight extends SmartDevice{
    @Override
    void turnOn() {
        System.out.println("Lights On");
    }
}
public class SmartDevice {
    void turnOn(){

    }
    public static void main(String[] args){
        SmartDevice[] device = new SmartDevice[3];
        device[0] = new SmartLight();
        device[1] = new SmartFan();
        device[2] = new SmartAc();

        for(int i=0;i<device.length;i++){
            device[i].turnOn();
        }
    }
}
