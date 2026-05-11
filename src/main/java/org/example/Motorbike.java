package org.example;

public class Motorbike extends Vehicle {

    @Override
    void move() {
        System.out.println("Motorbike is riding");
    }

    public String brand;
    int year;
    private int speed;

    public void setSpeed(int speed) {
        if (speed>= 200 && speed <= 220) {
            this.speed = speed;
            System.out.println("You are riding too fast and you will get a fine."); }
        else {
            System.out.println("Your speed is within the allowed limits."); }

    }




}
