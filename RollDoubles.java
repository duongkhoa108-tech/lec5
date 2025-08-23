
package lec5baitap;

import java.util.Random;
public class RollDoubles {
    public static void main(String[]args){
    Random random= new Random ();
    int Rollcount=0;
    int Die1,Die2;
   do{
       Die1=random.nextInt(6)+1;
       Die2=random.nextInt(6)+1;
      Rollcount++; 
   System.out.println("Roll"+Rollcount+":"+Die1+"and"+Die2);
   }while(Die1 != Die2);

System.out.println(" You rolled doubles after \" + rollCount + \" tries!\"");
}
}

