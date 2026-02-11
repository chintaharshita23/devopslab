import java.util.*;
public class Interest{ 
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in); 
         double amount=sc.nextDouble(); 
         double r=sc.nextDouble();
         double balance=amount;  
          double m=r/12/100;
         for(int i=1;i<=12;i++){
               double intr=balance*m; 
               balance+=intr;  
               System.out.println("month" +i +"=" +balance);
         }
    }
}