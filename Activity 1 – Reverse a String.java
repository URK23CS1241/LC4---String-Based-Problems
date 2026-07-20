package com.activity;

import java.util.Scanner;

public class Activity1 {

    public static void main(String[] args) {

        System.out.println("Register Number : URK23CS1241");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string : ");
        String str = sc.nextLine();

        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }

        System.out.println("Reversed String = " + rev);

        sc.close();
    }
}
