import java.util.*;
public class Ifelse {
    public static void main(String []args){
        Scanner pv = new Scanner(System.in);
        System.out.println("Enter your age");
        int age= pv.nextInt();
        System.out.println("Enter the nationality");
        String nationality = pv.next();

        if(age >= 18 && nationality.equals("Indian")){
            System.out.println("You are eligible to vote");
        }
        else if(age >= 18 && ! nationality.equals("Indian")){
             System.out.println("You are not an indian citizen");
        }  
        else{
            System.out.println("You are not eligible to vote");
        }
    }
}