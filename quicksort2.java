import java.util.*; 
public class quicksort2{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); 
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        } 
        quicksort(arr,0,n-1); 
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    } 
    static void quicksort(int arr[],int low,int high){
           if(low<high){ 
            int p=partition(arr,low,high);
            quicksort(arr,low,p-1);
            quicksort(arr,p+1,high);
           }
    } 
    static int partition(int arr[],int low,int high){
        int pivot=arr[high];
        int i=low-1;
        for(int j=low;j<high;j++){
            if(arr[j]<pivot){
                i++;
            int t=arr[i];
            arr[i]=arr[j];
            arr[j]=t;}
        } 
        int t=arr[i+1]; 
        arr[i+1]=arr[high];
        arr[high]=t; 
        return i+1;
    }
} 