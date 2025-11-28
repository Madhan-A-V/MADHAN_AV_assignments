class Vehicle{
    void start(){
        System.out.println("Vehicle is starting");
    }
}

class Car extends Vehicle{
    int door;
    Car(int door){
        this.door=door;
    }
    void showCar(){
        System.out.println("Car has "+door+" doors");
    }
}

class Bike extends Vehicle{
    int cc;
    Bike(int cc){
        this.cc=cc;
    }
    void showBike(){
        System.out.println("Bike engine: "+cc+" cc");
    }
}

public class TestVehicle{
    public static void main(String[] args){
        Car c=new Car(4);
        c.showCar();

        Bike b=new Bike(150);
        b.showBike();
    }
}
