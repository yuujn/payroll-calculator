package com.pluralsight;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String name = promptName(scan);
        double hoursWorked = promptHoursWorked(scan);
        double payRate = promptPayRate(scan);
        double grossPay = hoursWorked * payRate;
        System.out.printf("Name: %s, gross pay: $%.2f", name, grossPay);
    }
    static String promptName(Scanner scan) {
        System.out.print("Please enter your name: ");
        return scan.nextLine();
    }
    static double promptHoursWorked(Scanner scan) {
        System.out.print("Hours worked: ");
        return scan.nextDouble();
    }
    static double promptPayRate(Scanner scan) {
        System.out.print("Pay rate: ");
        return scan.nextDouble();
    }
}
