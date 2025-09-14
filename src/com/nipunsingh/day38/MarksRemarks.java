package com.nipunsingh.day38;
import java.util.Scanner;

public class MarksRemarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks (0-100): ");
        int marks = sc.nextInt();

        // Using if-else
        if (marks >= 90 && marks <= 100) {
            System.out.println("If-Else: Excellent");
        } else if (marks >= 75) {
            System.out.println("If-Else: Very Good");
        } else if (marks >= 50) {
            System.out.println("If-Else: Good");
        } else if (marks >= 35) {
            System.out.println("If-Else: Pass");
        } else if (marks >= 0) {
            System.out.println("If-Else: Fail");
        } else {
            System.out.println("Invalid marks.");
            return; // exit program if input is invalid
        }

        // Using switch
        switch (marks / 10) {
            case 10:
            case 9:
                System.out.println("Switch: Excellent");
                break;
            case 8:
            case 7:
                System.out.println("Switch: Very Good");
                break;
            case 6:
            case 5:
                System.out.println("Switch: Good");
                break;
            case 4:
                System.out.println("Switch: Pass");
                break;
            case 3: case 2: case 1: case 0:
                System.out.println("Switch: Fail");
                break;
            default:
                System.out.println("Invalid marks.");
        }

        sc.close();
    }
}
