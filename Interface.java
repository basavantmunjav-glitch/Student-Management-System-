interface SmartDevice {
    void turnOn();
    void turnOff();
}

class SmartFan implements SmartDevice {
    @Override
    public void turnOn() {
        System.out.println("Fan ON");
    }

    @Override
    public void turnOff() {
        System.out.println("Fan OFF");
    }
}

class SmartLight implements SmartDevice {
    @Override
    public void turnOn() {
        System.out.println("Light ON");
    }

    @Override
    public void turnOff() {
        System.out.println("Light OFF");
    }
}

class SmartAC implements SmartDevice {
    @Override
    public void turnOn() {
        System.out.println("AC ON");
    }

    @Override
    public void turnOff() {
        System.out.println("AC OFF");
    }
}

 class SmartHomeDemo {
    public static void main(String[] args) {

        SmartDevice device;

        device = new SmartFan();
        device.turnOn();
        device.turnOff();

        device = new SmartLight();
        device.turnOn();
        device.turnOff();

        device = new SmartAC();
        device.turnOn();
        device.turnOff();
    }
}