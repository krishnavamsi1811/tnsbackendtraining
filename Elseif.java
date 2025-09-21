import java.util.*;

public class Elseif {
   static void greatestnumber(int a,int b,int c) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number :");
        a=sc.nextInt();
        System.out.print("enter the number :");
        b=sc.nextInt();
      System.out.print("enter the number :");
        c=sc.nextInt();
        if (a >= b && a>=c){
            System.out.println("a is greatest : "+a);
        }
        else if(b >= c){
            System.out.println("b is greatest : "+b);
        }
        else {
            System.out.println("c is greatest : "+c);
        }

      }
    public static void main (String [] args) {
        greatestnumber(0, 0, 0);
        
    }

}
