
package lec5;
import java.util.Scanner;

public class DrawanIsoscelesTrianglewithAsterisks {
 public static void main(String[]args){
     Scanner scanner = new Scanner(System.in);

        System.out.print("Enter  height: ");
        int h = scanner.nextInt();
        for(int i=1;i<=h;i++){
            for(int space = 1; space<=h-1; space++){
            System.out.print("");
        }
 for(int j=1;j<=2*i-1;j++){
     if(i==h){
         System.out.print("*");
     }else{
        if(j==1|j<=2*-1){
            System.out.print("*");
        }else{
              System.out.print("*");
     } 
 }
 }
     System.out.println();
 
 }   
}
}
