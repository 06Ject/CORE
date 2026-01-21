package org.example.entity;

import java.util.ArrayList;
import java.util.List;

public class Car {

    private String brand;
    private String model;
    private int year;
    private int mileage;
    private List<Problem> problem = new ArrayList<>();

    public Car(String brand,
               String model,
               int year,
               int mileage) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.mileage = mileage;
    }

    public void addProblems(Problem problem) {
        this.problem.add(problem);
    }

    public List<Problem> getProblems() {
        return problem;
    }

    public boolean hasProblems() {
        return !problem.isEmpty();
    }


    public void printInfo() {
        System.out.println(brand + ", " + model + ", " + year + ", " + mileage + ", " + problem);
    }
}
