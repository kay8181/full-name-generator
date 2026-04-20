package com.pluralsight;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.Scanner;

public class FullNameApplication {
   private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Please enter your first name");
        String firstName = scanner.nextLine().trim();
        System.out.println("Enter your middle initial if you have one. Otherwise press enter");
        String  middleInitial = scanner.nextLine().trim();
        System.out.println("Please enter your last name");
        String lastName = scanner.nextLine().trim();
        System.out.println("Enter a sufffix if you have one. Otherwise press enter");
        String suffix = scanner.nextLine().trim();

        String fullName = firstName;
        boolean hasMiddleInitial = !middleInitial.isEmpty();
        if(hasMiddleInitial){
            fullName = fullName + " " + middleInitial + ".";
        }
        fullName = fullName + " " + lastName;

        boolean hasSuffix = !suffix.isEmpty();
        if(hasSuffix){
            fullName = fullName + ", " + suffix;
        }

        System.out.println(fullName);

    }
}
