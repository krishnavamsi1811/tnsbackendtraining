public class forloop {
     
   static void loop(int j) {
    int sum =0;
        for(int i=0;i<=j;i++){
            System.out.println(i);
        
            sum = sum + i;
        }
        System.out.println("sum of " + j + " numbers: " + sum);

    }
    public static void main (String [] args){
        loop(100);
    }
}
