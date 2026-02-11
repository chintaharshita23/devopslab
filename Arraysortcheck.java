import java.util.*; 
public class Arraysortcheck{ 
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in); 
        System.out.println("size:") ; 
        int n=sc.nextInt(); 
        int arr[]=new int[n]; 
         System.out.println("elements:") ;  
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        } 
        boolean a=true; 
        boolean b=true; 
        for(int i=0;i<n-1;i++){
            if (arr[i]>arr[i+1]){
                a=false;
            } 
            else if(arr[i]<arr[i+1]){ 
                b=false;
            }
        } 
        if (a){
            System.out.println("sorted in ascending order");
        }
       else  if (b){
            System.out.println("sorted in decending order");
        } 
        else{
            System.out.println("not sorted in any order");
        }
        sc.close();
    }
}
