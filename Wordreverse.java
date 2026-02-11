import java.util.*;
public class Wordreverse{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); 
        String s=sc.nextLine(); 
        String[] words=s.split(" "); 
        for(int i=0;i<=words.length-1;i++){
            for(int j=s.length()-1;j>=0;j--){
                System.out.print(s.charAt(j));
            } 
            break;
        }

    }
}