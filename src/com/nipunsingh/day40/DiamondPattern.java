package com.nipunsingh.day40;

import java.util.Scanner;

public class DiamondPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an odd number of rows: ");
        int n = sc.nextInt();
        if (n % 2 == 0) {
            System.out.println("Please enter an odd number.");
            return;
        }
        int mid = n / 2;
        for (int i = 0; i < n; i++) {
            int stars = i <= mid ? (2 * i + 1) : (2 * (n - i - 1) + 1);
            int spaces = (n - stars) / 2;
            for (int j = 0; j < spaces; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < stars; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}
