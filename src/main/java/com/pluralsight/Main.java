package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner Keyboard = new Scanner(System.in);
        double RegularSandwich = 5.45;
        double LargeSandwich = 8.95;
        System.out.println("1: Regular Sandwich ($5.45)");
        System.out.println("2: Large Sandwich ($8.95)");
        System.out.println("Please Enter 1 or 2");
        int Order = Keyboard.nextInt();

        if (Order == 1) {
            System.out.println("You've ordered a Regular");
            System.out.println("Please Enter Age:");
            int Age = Keyboard.nextInt();
            if (Age <= 17) {
                RegularSandwich -= (0.10 * RegularSandwich);
                System.out.printf("(Discount) Regular Sandwich Price: $%.2f", RegularSandwich);

            } else if (Age >= 65) {
                RegularSandwich -= (0.20 * RegularSandwich);
                System.out.printf("(Discount) Regular Sandwich Price: $%.2f", RegularSandwich);
            }
            else {
                System.out.printf("(No Discount) Regular Sandwich Price: $%.2f", RegularSandwich);
            }
        } else if (Order == 2) {
            System.out.println("You've ordered a Large");
            System.out.println("Please Enter Age:");
            int Age = Keyboard.nextInt();
            if (Age <= 17) {
                LargeSandwich -= (0.10 * LargeSandwich);
                System.out.printf("(Discount) Large Sandwich Price: $%.2f", LargeSandwich);

            } else if (Age >= 65) {
                LargeSandwich -= (0.20 * LargeSandwich);
                System.out.printf("(Discount) Large Sandwich Price: $%.2f", LargeSandwich);
            } else {
                System.out.printf("(No Discount) Large Sandwich Price: $%.2f", LargeSandwich);
            }
        }
    }
}
