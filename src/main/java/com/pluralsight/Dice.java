package com.pluralsight;

public class Dice 
{
    private int minValue;
    private int maxValue;

    public Dice() {
        this.minValue = 1;
        this.maxValue = 6;
    }

    public int roll() {
        return (int)(Math.random() * this.maxValue) + this.minValue;
    }
}
