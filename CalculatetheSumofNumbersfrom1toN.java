
package lec5baitap;
import java.util.Scanner;

public class CalculatetheSumofNumbersfrom1toN {
  public static void main(String[]args){
      Scanner scanner= new Scanner(System.in);
      System.out.print("Enter a positive integer N:");
      int N= scanner.nextInt();
      int sum=0;
      for(int i =1;i<=N;i++){
      sum+=i;
  }
 System.out.println("  the sum of all numbers from 1 to N");
  }   
}
