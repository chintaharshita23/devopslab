import java.util.*; 
public class MaximumWater{
    public static void main(String[] args) { 
        Scanner sc=new Scanner(System.in);
        System.out.println("size:"); 
        int n=sc.nextInt();
        int arr[]=new int[n]; 
        System.out.println("Elements"); 
        for(int i=0; i<n; i++){
               arr[i]=sc.nextInt();
        } 
        int max=0; 
        int l=0;
        int r=arr.length-1;
        int area=0;
        while(l<r){
            area=(r-l)*Math.min(arr[l],arr[r]);
            if(area>max) max=area;
            if(arr[i]<=arr[r]){
                l++;
            }else{
                r--;
            }
        } 
        System.out.println(+area);
    }
}
