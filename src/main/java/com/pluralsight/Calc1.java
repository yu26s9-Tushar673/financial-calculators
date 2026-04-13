package com.pluralsight;

import java.util.Scanner;

public class Calc1 {

    public static void calc1(double loan, double interest, int time)
    {
        double monthlyPayment;
        double monthlyInterest = interest / 12;

        monthlyPayment = loan * ((monthlyInterest * Math.pow(1 + monthlyInterest, 12 * time))) / ((Math.pow(1 + monthlyInterest, 12 * time) - 1 ));

        double interestPaid = (monthlyPayment * (12 * time) - loan);

        System.out.printf("Monthly Payment : $%.2f", monthlyPayment);
        System.out.printf("\nTotal Interest : $%.2f", interestPaid);
    }

    public static void calc2()
    {
        //
    }

    static void main()
    {
        double loanAmount;
        double interestRate;
        int loanLen;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the Total amount of the loan: ");
        loanAmount = scanner.nextDouble();
        System.out.print("Enter the interest rate: ");
        interestRate = (scanner.nextDouble() / 100);
        System.out.print("Enter the the number of years of the loan: ");
        loanLen = scanner.nextInt();

        calc1(loanAmount,interestRate,loanLen);

    }
}
