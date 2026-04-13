package com.pluralsight;

import java.util.Scanner;

public class Calc3
{
    public static void calc3(double mPayout, double interest, int years)
    {
        double presentValue;

        presentValue = mPayout * (1 - Math.pow(1 + interest, -(years * 12))) / interest ;
        System.out.printf("Present Value : $%.2f", presentValue);
    }

    static void main()
    {
        double monthlyPayout;
        double interestRate;
        int numYears;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter monthly payout : ");
        monthlyPayout = scanner.nextDouble();
        System.out.print("Enter interest rate : ");
        interestRate = scanner.nextDouble() / 1200;
        System.out.print("Enter the number of years : ");
        numYears = scanner.nextInt();

        calc3(monthlyPayout, interestRate, numYears);
    }
}
