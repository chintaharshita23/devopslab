import java.util.*;
public class Nonrepeating{ 
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in); 
       String n=sc.nextLine().toLowerCase(); 
         int freq[]=new int[26];  
         for(int i=0;i<n.length();i++){ 
             char ch=n.charAt(i); 
             if(ch>='a'&& ch<='z'){
                freq[ch-'a']++;}
         }  
         for(int i=0;i<n.length();i++){
             char ch=n.charAt(i); 
             if(ch>='a'&& ch<='z'&& freq[ch-'a']==1){
                System.out.println(ch);
               return; }
         }
    }
}