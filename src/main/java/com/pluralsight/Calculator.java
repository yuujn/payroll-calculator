package com.pluralsight;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Please enter your name: ");
        String name = scan.nextLine();
        System.out.print("Hours worked: ");
        double hoursWorked = scan.nextDouble();
        System.out.print("Pay rate: ");
        double payRate = scan.nextDouble();
        double grossPay = hoursWorked * payRate;
        System.out.printf("Name: %s, gross pay: $%.2f", name, grossPay);
    }
}
