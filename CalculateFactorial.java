
package lec5baitap;
import java.util.Scanner;
public class CalculateFactorial {
  public static void main(String[]args){
      Scanner scanner = new Scanner(System.in);
       System.out.print("Enter a non-negative integer N:");
       int N = scanner.nextInt();
  if(N<0){
      System.out.println("Factorial is not defined for negative numbers.");
    return ;
  }
      long factorial = 1;
 for(int i=1;i<=N;i++){
     factorial*=i;
 }
  System.out.println("The factorial of " + N + " is: " + factorial);
  }  
}
