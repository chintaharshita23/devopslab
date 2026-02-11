import java.util.*;
public class SetZero{
     public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        int arr[][]={{1,2,3},{0--------------,9,8},{2,0,4}};
        int r[]=new int[arr.length];
        int c[]=new int[arr[0].length];
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                if(arr[i][j]==0){
                    r[i]=-1;
                    c[j]=-1;
                }    
            }
        } 
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                if(r[i]==-1||c[j]==-1){
                    arr[i][j]=0;
                }
            }
        } 
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
     }
}
