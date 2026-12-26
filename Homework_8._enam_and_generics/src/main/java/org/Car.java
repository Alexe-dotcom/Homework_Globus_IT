package org;

import org.ILights;
import org.Transport;

public class Car extends Transport implements ILights {

    private boolean isOn;
    private static boolean isBox;
    private BodyType bodyType;

    public Car(float speed, int weight, String color, byte[] coordinate, boolean isBox, BodyType bodyType) {
        super(speed, weight, color, coordinate);
        this.isBox = isBox;
        this.bodyType = bodyType;
    }

    public Car(float speed, int weight, String color, byte[] coordinate) {
        super(speed, weight, color, coordinate);
    }

    public Car(float speed, int weight, String color, byte[] coordinate, boolean isBox) {
        super(speed, weight, color, coordinate);
        this.isBox = isBox;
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

    public static void setBox(boolean box) {
        isBox = box;
    }

    static <publicoid> publicoid getBox() {
        if(isBox)
            System.out.println("Коробка: автоматическая");
        else
            System.out.println("Коробка: механическая");
        return null;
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