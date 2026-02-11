import java.util.Scanner;

public class MergeSort {
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
        System.out.print("enter array size: ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter array elements : ");
        for(int i=0;i<arr.length;i++){
                arr[i]=sc.nextInt();
        }
        int l=0;
        int u=arr.length-1;
        int b[]=new int[arr.length];
        merge(arr, l, u);
        for(int i=0;i<arr.length;i++){
               System.out.print(arr[i]+" ");
        }
        sc.close();
   }
    static void merge(int arr[],int l,int u){
        if(l<u){
            int mid=(l+u)/2;
            merge(arr, l, mid);
            merge(arr, mid+1, u);
            mergesort(arr,l,mid,u);
        }
   }
   static void mergesort(int arr[],int l,int mid,int u){
        int i=l;
        int j=mid+1;
        int k=l;
        int b[]=new int[arr.length];
        while(i<=mid&&j<=u){
            if(arr[i]<arr[j]){
                b[k]=arr[i];
                i++;
            }
            else{
                b[k]=arr[j];
                j++;
            }
            k++;
        }
        if(i>mid){
            while(j<=u){
                b[k]=arr[j];
                j++;k++;
            }
        }
        else {
            while(i<=mid){
                b[k]=arr[i];
                i++;k++;
            }
        }
        for(int x=l;x<=u;x++){
            arr[x]=b[x];
        }
   }
   
}

