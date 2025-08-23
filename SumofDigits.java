
package lec5baitap;

import java.util.Scanner;
public class SumofDigits {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
System.out.print("Enter a positive integer:");
int num=scanner. nextInt();
 int sum =0;
                
    while(num > 0){
      int digit = num % 10;
    sum+=digit;
    num/=10;
                }
    System.out.println("The sum of the digits is: +sum");
    }
}