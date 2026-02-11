import java.util.*;
public class Numalpha{ 
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); 
        int n=sc.nextInt();  
        int s=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){ 
                if (s%2==0){
                     System.out.print("* ");
                } 
                 else{
                    System.out.print(s + " "); 
                    
                 } 
            s=s+1;
            } 
            System.out.println();
        }
    }
}