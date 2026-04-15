package com.pluralsight;

public class App 
{
    public static void main(String[] args) {
        Dice dice = new Dice();
        
        int roll1, roll2;
        int twoCounter = 0, fourCounter = 0, sixCounter = 0, sevenCounter = 0;
        for (int i = 0; i < 100; i++) {
            roll1 = dice.roll();
            roll2 = dice.roll();
            int roll = roll1 + roll2;
            System.out.printf("Roll %d: %d - %d. Sum: %d\n", i + 1, roll1, roll2, roll);

            switch (roll) {
                case 2:
                    twoCounter++;
                    break;
                case 4:
                    fourCounter++;
                    break;
                case 6:
                    sixCounter++;
                    break;
                case 7:
                    sevenCounter++;
                    break;
            }
        }
        System.out.printf("2 was rolled %d times\n", twoCounter);
        System.out.printf("4 was rolled %d times\n", fourCounter);
        System.out.printf("6 was rolled %d times\n", sixCounter);
        System.out.printf("7 was rolled %d times\n", sevenCounter);
    }
}
