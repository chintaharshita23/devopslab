import java.util.*;
public class Discount{
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in); 
    int amount=sc.nextInt(); 
    double gst=0.18; 
    System.out.println("1.JIO 2.AIRTEL 3.VI"); 
    int ch=sc.nextInt();  
    double calculated_gst=amount*gst;
    double d=0; 
    if (ch==1){
       d=amount*0.05; 
       double amt=(amount+calculated_gst)-d;
       System.out.println(amt);
    } 
    else if (ch==2){
       d=amount*0.04; 
       double amt=(amount+calculated_gst)-d;
       System.out.println(amt);
    } 
    else if (ch==3){
       d=amount*0.03; 
       double amt=(amount+calculated_gst)-d;
       System.out.println(amt);
    }
}
}