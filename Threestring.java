import java.util.*;
public class Threestring{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); 
        String s1=sc.nextLine();  
        String s2=sc.nextLine(); 
        String s3=sc.nextLine();  
        if (s3.length()==s2.length()){ 
         for(int i=0;i<s3.length();i++){

            if (s3.charAt(i)=='A') {
                s1=s2.charAt(i)+s1;
            } 
            else if(s3.charAt(i)=='M'){
                s1=s1+s2.charAt(i);
            }
                  
         } 

        } 
        System.out.println(s1);
        
    }
}