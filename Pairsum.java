import java.util.*; 
public class Pairsum{
       public static void main(String[] args) {
           Scanner sc=new Scanner(System.in);
           int target=sc.nextInt();
           int n=sc.nextInt(); 
           int arr[]=new int[n]; 
           for(int i=0;i<n;i++){
             arr[i]=sc.nextInt();
           } 
           int l=0;
           int j=arr.length-1;
           while(l<j){
               int sum=arr[l]+arr[j]; 
               if(sum==target){ 
               
                return;
               }
               else if(sum<target){
                l++;
               }
               else {
                j--;
               }
           } 
           System.out.println("No pair found");
       }
}