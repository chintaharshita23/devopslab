import java.util.*;
public class Arrayzero{ 
    public static void main(String[] args) { 
        Scanner sc=new Scanner(System.in); 
     
        
        int c=0; 
        System.out.println("size:") ; 
           int n=sc.nextInt();
        int arr[]=new int[n];  
         System.out.println("elements:") ;  
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        } 
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                arr[c]=arr[i];
                c++;
            }
        }
        for(int i=c;i<arr.length;i++){
            arr[i]=0;
        }
        for(int i=0;i<n;i++){
           System.out.print(arr[i]);
        } 
    }
}