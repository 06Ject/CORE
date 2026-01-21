package org.example.entity;

public enum Complexity {

    EASY(1),
    MEDIUM(3),
    HARD(8);

    private final int hoursToFix;

    Complexity(int hoursToFix){
        this.hoursToFix = hoursToFix;
    }

    public int getHoursToFix() {
        return hoursToFix;
    }
}
