import java.util.*;
public class linearSearch{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);  
        System.out.print("Enter size and key");
        int n=sc.nextInt(); 
        int key=sc.nextInt(); 
        int count=0;
        int arr[]=new int[n]; 
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        } 
        for(int i=0;i<n;i++){
            if(arr[i]==key){
                System.out.println("key found at" +i); 
                count++; 
                break;
            }
        } 
        if(count==0){
            System.out.println("Element not found");
        }
    }
}