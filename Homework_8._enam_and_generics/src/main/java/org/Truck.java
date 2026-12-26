package org;

import org.ILights;
import org.Transport;

public class Truck extends Transport implements ILights {

    private boolean isOn;
    private static boolean isLoaded;
    private BodyType bodyType;

    public Truck(int weight, String color, byte[] coordinate, BodyType bodyType) {
        super(weight, color, coordinate);
        this.isLoaded = isLoaded;
        this.bodyType = bodyType;
    }

    public Truck(int weight, String color, byte[] coordinate) {
        super(weight, color, coordinate);
    }

    public Truck(int weight, String color, byte[] coordinate, boolean isLoaded) {
        super(weight, color, coordinate);
    }

    public BodyType getBodyType() {
        return bodyType;
    }
    public void setBodyType(BodyType bodyType) {
        this.bodyType = bodyType;
    }

    @Override
    public void moveObject(float speed) {
        coordinate[0] = (byte) (coordinate[0] + (int) speed);
        System.out.println("Объект движется со скоростью: " + speed);
        System.out.println("Новые координаты:");
        System.out.println("Тип кузова: " + bodyType);
        for (byte b : coordinate) {
            System.out.println(b);
        }
    }

    public static void setLoaded(boolean loaded){
        isLoaded = loaded;
    }

    public static void getLoaded () {
        if (isLoaded)
            System.out.println("Грузовик загружен");
        else
            System.out.println("рузовик не загружен");
    }

    @Override
    public void setLight(boolean set) {
        this.isOn = set;
    }

    @Override
    public void blinkLight() {
        System.out.println("Мерцание фар");
    }
}