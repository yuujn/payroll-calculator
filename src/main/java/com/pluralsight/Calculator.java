package com.pluralsight;

import java.util.Scanner;

public class Calculator {
    static Scanner scan;
    public static void main(String[] args) {
        scan = new Scanner(System.in);
        String name = promptName();
        double hoursWorked = promptHoursWorked();
        double payRate = promptPayRate();
        double grossPay = hoursWorked * payRate;
        System.out.printf("Name: %s, gross pay: $%.2f", name, grossPay);
    }
    static String promptName() {
        System.out.print("Please enter your name: ");
        return scan.nextLine();
    }
    static double promptHoursWorked() {
        System.out.print("Hours worked: ");
        return scan.nextDouble();
    }
    static double promptPayRate() {
        System.out.print("Pay rate: ");
        return scan.nextDouble();
    }
}
