package org;

public class Vehicle{
    public static void main(String[] args) {
        Car BMW = new Car(250.5f, 2500, "Black", new byte[] {100, 0, 120}, true);
        Car.setBox(true);
        Car.getBox();
        BMW.moveObject(50f);
        BMW.setLight(true);
        BMW.blinkLight();

        System.out.println("----------------------------");
        Truck truck = new Truck(5600, "Blue", new byte[] {0, 0, 0});
        Truck.setLoaded(true);
        Truck.getLoaded();
        truck.moveObject(150f);
        truck.setLight(true);
        truck.blinkLight();
    }
}