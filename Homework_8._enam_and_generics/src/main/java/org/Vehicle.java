package org;

import org.Car;
import org.Truck;

// В этой Д/З добавил тип кузова как к BMW, так и к Truck. Также добавил использование дженериков Garage

public class Vehicle {
    public static void main(String[] args) {
        Car BMW = new Car(250.5f, 2500, "Black", new byte[] {100, 0, 120}, true, BodyType.SEDAN);
        Car.setBox(true);
        Car.getBox();
        BMW.moveObject(50f);
        BMW.setLight(true);
        BMW.blinkLight();

        System.out.println("----------------------------");
        Truck truck = new Truck(5600, "Blue", new byte[] {0, 0, 0}, BodyType.Tarpaulin_covered);
        Truck.setLoaded(true);
        Truck.getLoaded();
        truck.moveObject(150f);
        truck.setLight(true);
        truck.blinkLight();
        System.out.println("----------------------------");

        Garage<Transport> garage = new Garage<>();

        garage.add(BMW);
        garage.add(truck);

        System.out.println("В гараже: " + garage.size() + " транспортных средств");
        System.out.println("Первый: " + garage.get(0));
        System.out.println("Второй: " + garage.get(1));
    }
}