import java.util.*; 
public class Arraysecondmax{ 
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in); 
        System.out.println("size:") ; 
        int n=sc.nextInt(); 
        int arr[]=new int[n]; 
         System.out.println("elements:") ;  
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        } 
        int maxx=Integer.MIN_VALUE ;
        int secondmaxx=Integer.MIN_VALUE;
        System.out.println("SecondMax element in array:") ;  
        for(int i=0;i<n;i++){
           if (arr[i]>maxx){
            secondmaxx=maxx;
            maxx=arr[i];     
           }  
           else if(arr[i]>secondmaxx && arr[i]!=maxx){
             secondmaxx=arr[i];
           }     
        } 
        System.out.println(secondmaxx);
    }
}