import java.util.*;
public class Array2d{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); 
        int n=sc.nextInt(); 
        int m=sc.nextInt(); 
        int arr[][]=new int[m][n]; 
        System.out.println("Enter array elemntns:"); 
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
               System.out.print(arr[i][j]);
            } 
            System.out.println();
        } 
        