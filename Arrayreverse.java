import java.util.*; 
public class Arrayreverse{ 
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in); 
        System.out.println("size:") ; 
        int n=sc.nextInt(); 
        int arr[]=new int[n];  
        
         System.out.println("elements:") ;  
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        } 
        System.out.println("Reverse array:") ;  
        for(int i=0,j=arr.length-1;i<j;i++,j--){
             int temp=arr[i]; 
             arr[i]=arr[j];
             arr[j]=temp;
        } 
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}