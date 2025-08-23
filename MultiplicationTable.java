package lec5baitap;

import java.util.Scanner;

public class MultiplicationTable {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number (2-9):");
        int num = scanner.nextInt();
        if (num < 2 || num > 9) {
            System.out.println("Enter a number between 2 and 9.");

        } else {
         System.out.println("Multiplication Table of " + num + ":");
      for (int i = 1; i < 9; i++) {
                System.out.println(num + " x " + i + " = " + (num * i));
      }
      }   
scanner.close();
    }
}
