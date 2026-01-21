package org.example.entity;

public class Problem {

    private final String description;
    private final Complexity complexity;
    private final int price;


    public Problem(String description, Complexity complexity, int price) {
        this.description = description;
        this.complexity = complexity;
        this.price = price;
    }

    public void printInfo(){
        System.out.println(description + ", " + complexity + ", " + price);    }

    @Override
    public String toString() {
        return "Problem{" +
                "description='" + description + '\'' +
                ", complexity=" + complexity +
                ", price=" + price +
                '}';
    }
}
