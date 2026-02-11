import java.util.*;
public class SlidingWindow{
public static void main(String[] args) { 
        Scanner sc=new Scanner(System.in);
        System.out.println("size:"); 
        int n=sc.nextInt();
        int arr[]=new int[n]; 
        System.out.println("Elements"); 
        for(int i=0; i<n; i++){
               arr[i]=sc.nextInt();
        }  
        int windowsum=0; 
        int maximum=0; 
        int k=sc.nextInt();
        for(int i=0;i<n;i++){
            windowsum+=arr[i];
        } 
        maximum=windowsum ; 
        for(int i=k;i<arr.length;i++){
            windowsum=windowsum+arr[i]-arr[i-k]; 
            maximum=Math.max(maximum,windowsum);
        } 
        System.out.println(+maximum);
}}