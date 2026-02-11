import java.util.*; 
public class Arrayfreq{ 
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in); 
        System.out.println("size:") ; 
        int n=sc.nextInt(); 
        int arr[]=new int[n];  
        int count=0;
        int frq[]=new int[arr.length+1];
         System.out.println("elements:") ;  
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        } 
        for(int i=0;i<arr.length;i++){
            frq[arr[i]]++;
        } 
        for(int i=0;i<frq.length;i++){ 
            if(frq[i]==1){
            count++;}
        }
        System.out.println(count);
    }
}