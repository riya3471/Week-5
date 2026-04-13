package week5workshop;

abstract class Vehicle {
    abstract void wheel();

    void door() {
        System.out.println("Vehicle has doors");
    }
}

class Bus extends Vehicle {

    void wheel() {
        System.out.println("Bus has 6 wheels");
    }
}

class TestVehicle {
    public static void main(String[] args) {

        Bus b = new Bus();

        b.wheel();  
        b.door();    
    }
}