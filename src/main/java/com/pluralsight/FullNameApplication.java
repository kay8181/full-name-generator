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

        //Created new string and equaled it to first name
        String fullName = firstName;
        //created boolean and if statement to test if user has middle initial
        boolean hasMiddleInitial = !middleInitial.isEmpty();
        if(hasMiddleInitial){
            // taking full name and updating to include middle initial if they have one
            fullName = fullName + " " + middleInitial + ".";
        }
        //updating full name to include last name
        fullName = fullName + " " + lastName;

        //created boolean to test if user has a suffix
        boolean hasSuffix = !suffix.isEmpty();
        if(hasSuffix){
            fullName = fullName + ", " + suffix;
        }
        //printing user's full name
        System.out.println(fullName);

    }
}
