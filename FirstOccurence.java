import java.util.*;
public class FirstOccurence{
public static void main(String[] args) { 
        Scanner sc=new Scanner(System.in);
        System.out.println("size:"); 
        int n=sc.nextInt();
        int arr[]=new int[n]; 
        System.out.println("Elements"); 
        for(int i=0; i<n; i++){
                  arr[i]=sc.nextInt();
        } 
         System.out.println("Key");     
        int key=sc.nextInt();
        int left=0; 
        int right=arr.length-1; 
        int ans=-1;
        while(left<=right){
            int mid=(left+right)/2; 
            if(arr[mid]==key){ 
                ans = mid;
                right=mid-1;
            } 
            else if(arr[mid]<key){
                 left=mid+1;
            } 
            else {
                right=mid-1;
            } 
         } 
         if(ans==-1){
                 System.out.println("no element");
         } 
         else{
            System.out.println(ans);
         }
} 
}
