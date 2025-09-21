public class Typecasting {
    public static void main(String []args){
         //two types of type casting

         //1.Implicit casting-automatically converts from one data type to another
         //It prevents data loss

         short a=10;
         int b=a;
         System.out.println(b);

         int c=1;
         float d =c;
         System.out.println(d);

         //2.Explicit casting-manual conversion of a variable from one data type to another

         double x=9.58;
         int n=(int)x;
         System.out.println(n);

         long p=2345665l;
         int q=(int) p;
         System.out.println(q);

    }
    
}
