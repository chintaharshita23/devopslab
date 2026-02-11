import java.util.*;
public  class Recursionreverse{ 
     public static void main(String[] args) {
      Scanner sc=new Scanner(System.in); 
       Recursionreverse r=new Recursionreverse();
      int n=sc.nextInt();  
      System.out.println(r.reverse(n," "));
       }
      String reverse(int n,String rev){  
        if(n==0) return rev; 
        rev= rev+n%10; 
        return reverse((n/10),rev);
      } 
     
     
}