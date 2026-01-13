package org.example.entity;

public class Car {

    private String brand;
    private String model;
    private int year;
    private int mileage;

    public Car(String brand,
               String model,
               int year,
               int mileage){
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.mileage = mileage;
    }

    public void printInfo(){
        System.out.println(brand + ", " + model + ", " + year + ", " + mileage);
    }
}
