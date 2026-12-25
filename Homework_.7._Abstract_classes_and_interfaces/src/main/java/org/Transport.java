package org;

public abstract class Transport {

    public Transport() {}

    private float speed;
    private int weight;
    private String color;
    protected byte[] coordinate;

    public Transport(float speed, int weight, String color, byte[] coordinate) {
        System.out.println("Object created");
        setValues(speed, weight, color, coordinate);
        System.out.println(getValues());
    }

    public Transport(int weight, String color, byte[] coordinate) {
        System.out.println("Object created");
        this.weight = weight;
        this.color = color;
        this.coordinate = coordinate;
        System.out.println(getValues());
    }

    public abstract void moveObject(float speed);

    protected void setValues(float speed, int weight, String color, byte[] coordinate) {
        this.speed = speed;
        this.weight = weight;
        this.color = color;
        this.coordinate = coordinate;
    }
    protected String getValues() {
        String info = "Object speed: " + this.speed + ". \nWeight: " + this.weight + ". \nColor: " + this.color + ".\n";
        String infoCoordinates = "Coordinates:\n";
        for (int i = 0; i < coordinate.length; i++)
            infoCoordinates += coordinate[i] + "\n";
        return info + infoCoordinates;
    }
}
