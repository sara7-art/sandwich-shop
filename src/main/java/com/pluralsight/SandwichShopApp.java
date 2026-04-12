package com.pluralsight;
import java.util.Scanner;
public class SandwichShopApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //display home screen//
        System.out.println("Welcome to Sara's Sandwich Shop App");
        System.out.println("Here are our sandwich prices: ");
        //display prices//
        double regularPrice = 5.45;
        double largePrice = 8.95;
        System.out.println("Regular sandwich price: $" + regularPrice);
        System.out.println("Large sandwich price: $" + largePrice);

        //choice//
        System.out.println("Choose sandwich size:");
        System.out.println("1 = Regular");
        System.out.println("2 = Large");
        int size = scanner.nextInt();
        //get user answer from sandwich loaded//
        System.out.println("Would you like your sandwich loaded?");
        String loaded = scanner.next();
        double total = 0;
        if (size == 1) {
            total = regularPrice;
        } else if (size == 2) {
            total = largePrice;
        }
        if (loaded.equalsIgnoreCase("yes")){
            if (size == 1) {
                total = total + 1.00;
            } else if (size == 2) {
                total = total + 1.75;
            }
            System.out.println("Loaded sandwich added!");
        } else {
            System.out.println("Regular sandwich selected.");

            System.out.println("Total price: $" + total);
        }

        //let's check if you're eligible for a discount//
        System.out.print("How old are you?");
        int age = scanner.nextInt();
        if (age <= 17) {
            System.out.println("You receive a 10% discount");
        } else if (age >= 65) {
            System.out.println("You receive a 20% discont");
        } else {
            System.out.println("No discount");


        }

        }


    }