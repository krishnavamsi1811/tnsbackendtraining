public class Opeator {
    public static void main(String []args){


        //Unary operator need only one operrator
         //if increment or decrement is not stored in any variable
         int a=5;
         a++;//it is not stored in any variable so it increment furtherly
         System.out.println("the value of a is : "+a); //6


         //if an increment and decrement stored in other variable
         int b=6;
         int c=b++;
         System.out.println("the actual of c:"+c); //5

         // prefix decrement 
         int f=10;
         int g=--f;
         System.out.println("the value of f if :"+g);

         //prefix increment
         int u=15;
         int v=++u;
         System.out.println("the value of v is:"+v);


         //binary operator needs 3 operands
         int p=6,q=10;
         int r=p+q;
         System.out.println("sum of the values: "+r);

         //Ternary operator
         int s=24;
         int t=27;
         int w=(t<s)?t:s;
         System.out.println("the w value is: "+w);
    }
}
