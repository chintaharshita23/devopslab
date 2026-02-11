import java.util.*;
public class Reverse{
    public static void main(String[] args){ 
       Scanner sc=new Scanner(System.in);
       int n=sc.nextInt(); 
       int s=0; 
       int p=n;
       while (n!=0){    
           int r=n%10; 
           s=s*10+r; 
           n=n/10;
       } 
if(s==p){
    System.out.println("palindrome");
   } 
else{
    System.out.println("not a palindrome");
}
    }
}


