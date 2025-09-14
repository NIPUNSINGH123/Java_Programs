package com.nipunsingh.day37;

public class AllOperators {
        public static void main(String[] args) {
            int a = 10;
            int b = 5;

            a += b;
            System.out.println("a += b : " + a);

            a -= b;
            System.out.println("a -= b : " + a);

            a *= b;
            System.out.println("a *= b : " + a);

            a /= b;
            System.out.println("a /= b : " + a);

            a %= b;
            System.out.println("a %= b : " + a);

            System.out.println("a == b : " + (a == b));
            System.out.println("a != b : " + (a != b));
            System.out.println("a > b  : " + (a > b));
            System.out.println("a < b  : " + (a < b));
            System.out.println("a >= b : " + (a >= b));
            System.out.println("a <= b : " + (a <= b));

            boolean x = true, y = false;
            System.out.println("x && y : " + (x && y));
            System.out.println("x || y : " + (x || y));
            System.out.println("!x     : " + (!x));

            int marks = 75;
            String result = (marks >= 40) ? "Pass" : "Fail";
            System.out.println("Ternary Result: " + result);
        }
    }

