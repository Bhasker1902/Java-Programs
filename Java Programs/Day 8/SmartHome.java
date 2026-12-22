abstract class Device {
    final int deviceId;
    Device(int id) {
        deviceId = id;
    }
    abstract void switchOn();
    void switchOff() {
        System.out.println("Device switched OFF");
    }
    void displayId() {
        System.out.println("Device ID: " + deviceId);
    }
}
class Light extends Device {
    Light(int id) {
        super(id);
    }
    void switchOn() {
        System.out.println("Light is ON");
    }
}
class Fan extends Device {
    Fan(int id) {
        super(id);
    }
    void switchOn() {
        System.out.println("Fan is ON");
    }
}
class AirConditioner extends Device {
    AirConditioner(int id) {
        super(id);
    }
    void switchOn() {
        System.out.println("Air Conditioner is ON");
    }
}
public class SmartHome {
    public static void main(String[] args) {
        Device d1 = new Light(101);
        d1.displayId();
        d1.switchOn();
        d1.switchOff();
        Device d2 = new Fan(102);
        d2.displayId();
        d2.switchOn();
        d2.switchOff();
        Device d3 = new AirConditioner(103);
        d3.displayId();
        d3.switchOn();
        d3.switchOff();
    }
}
