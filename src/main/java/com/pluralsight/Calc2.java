package com.pluralsight;

import java.util.Scanner;

public class Calc2
{
    public static void calc2(double deposit, double interest, int years)
    {
        double interestEarned;
        double futureVal;

        futureVal = deposit * Math.pow(1 + (interest / 365), 365 * years);
        interestEarned = futureVal - deposit;

        System.out.printf("Future Value: $%.2f", futureVal);
        System.out.printf("\nInterest Earned: $%.2f", interestEarned);
    }
    static void main()
    {
        double depositAmount;
        double interestRate;
        int numYears;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a deposit amount: ");
        depositAmount = scanner.nextDouble();
        System.out.print("Enter the interest: ");
        interestRate = scanner.nextDouble() / 100;
        System.out.print("Enter the number of years: ");
        numYears = scanner.nextInt();

        calc2(depositAmount, interestRate, numYears);
    }

}
