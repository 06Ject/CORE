package org.example.entity;

public class Mechanic {

    private String name;
    private int experience;

    public  Mechanic(String name,
                     int experience) {
    this.name = name;
    this.experience = experience;
    }

    public void printInfo(){
        System.out.printf(name + ", " + experience);;
    }
}
