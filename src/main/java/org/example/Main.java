package org.example;

import org.example.entity.Car;
import org.example.entity.Complexity;
import org.example.entity.Mechanic;
import org.example.entity.Problem;

public class Main {
    public static void main(String[] args) {

        Car toyota = new Car("Toyota", "Corolla", 12, 500000);
        Car opel = new Car("Opel", "Astra", 15, 200000);
        Car bmw = new Car("BMW", "M5", 4, 99999);


        Mechanic alesha = new Mechanic("Alexey", 1);
        Mechanic volodya = new Mechanic("Vladimir", 25);

        Problem problem1 = new Problem("Спущено колесо", Complexity.EASY, 1500);
        Problem problem2 = new Problem("Нету дна", Complexity.HARD, 30000);

        toyota.addProblems(problem1);
        toyota.addProblems(problem2);

        toyota.printInfo();
        opel.printInfo();
        bmw.printInfo();

        alesha.printInfo();
        volodya.printInfo();
    }
}