package org.example;

import org.example.entity.Car;
import org.example.entity.Mechanic;

public class Main {
    public static void main(String[] args) {

        Car toyota = new Car("Toyota","Corolla", 12, 500000);
        Car opel = new Car("Opel", "Astra", 15, 200000);
        Car bmw = new Car("BMW", "M5", 4, 99999);


        Mechanic alesha = new Mechanic("Alexey", 1);
        Mechanic volodya = new Mechanic("Vladimir", 25);

        toyota.printInfo();
        opel.printInfo();
        bmw.printInfo();

        alesha.printInfo();
        volodya.printInfo();
    }
}