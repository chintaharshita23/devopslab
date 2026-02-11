import java.util.*; 
public class Arraymax{ 
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in); 
        System.out.println("size:") ; 
        int n=sc.nextInt(); 
        int arr[]=new int[n]; 
         System.out.println("elements:") ;  
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        } 
        int maxx=Integer.MIN_VALUE;
        System.out.println("Max element in array:") ;  
        for(int i=0;i<n;i++){
           if (arr[i]>maxx){
             maxx=arr[i];
           } 
        } 
        System.out.println(maxx);
    }
}