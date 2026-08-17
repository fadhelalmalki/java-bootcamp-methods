package org.example;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner s = new Scanner(System.in);

        // For Q1:
//        System.out.println("Input the first number: ");
//        int firstNum = s.nextInt();
//        System.out.println("Input the second number: ");
//        int secondNum = s.nextInt();
//        System.out.println("Input the third number: ");
//        int thirdNum = s.nextInt();
//
//        int[] q1Array = {firstNum, secondNum, thirdNum};
//        System.out.println("The smallest value is " + findSmallestNumber(q1Array));

        // For Q2:
//        System.out.println("Input any number: ");
//        int anyNum = s.nextInt();
//        System.out.println("The number is " + checkNumberSign(anyNum) );

        // For Q3:
//        System.out.println("1. A password must have at least ten characters.");
//        System.out.println("2. A password consists of only letters and digits.");
//        System.out.println("3. A password must contain at least two digits.");
//        System.out.println("Input a password (You are agreeing to the above Terms and Conditions.): ");
//        String password = s.nextLine();
//        System.out.println("Password is " + checkPassword(password) + ": " + password);

    }

    // Q1: To find the smallest number among three numbers
//    static double findSmallestNumber(int[] intArray) {
//        int smallest = intArray[0];
//        for (int i = 0; i < intArray.length; i++) {
//            if (smallest > intArray[i]) {
//                smallest = intArray[i];
//            }
//        }
//        return smallest;
//    }

    // Q2: To check if the entered number is negative or positive or zero
//    static String checkNumberSign(int number){
//        String sign = "";
//
//        if(number < 0){
//            sign = "negative";
//        }
//        else if(number > 0){
//            sign = "positive";
//        }
//        else if(number == 0){
//            sign = "zero";
//        }
//        return sign;
//    }


    // Q3: To check a string is a valid password
//    static String checkPassword(String password) {
//        String validity = "";
//        int digitCounter = 0;
//        boolean hasLetter = false;
//
//        if (password.length() >= 10) {
//
//            for (int i = 0; i < password.length(); i++) {
//                char c = password.charAt(i);
//                if (Character.isDigit(c) || Character.isLetter(c)) {
//
//                    if (Character.isDigit(c)) {
//                        digitCounter++;
//                    }
//                    if(Character.isLetter(c)) {
//                        hasLetter = true;
//                    }
//                } else {
//                    validity = "invalid";
//                }
//            }
//
//            if (digitCounter >= 2 && hasLetter == true) {
//                validity = "valid";
//            } else {
//                validity = "invalid";
//            }
//
//        }else{
//            validity = "invalid";
//        }
//
//        return validity;
//
//    }
}
