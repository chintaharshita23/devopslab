import java.util.*;
public  class Recursionsumofdigits{ 
     public static void main(String[] args) {
      Scanner sc=new Scanner(System.in); 
       Recursionsumofdigits r=new Recursionsumofdigits();
      int n=sc.nextInt();  
      System.out.println(r.sum(n));
       }
      int sum(int n){ 
        if (n==0) return 0; 
        return n%10+sum(n/10);
      } 
     
     
}