import java.util.*; 
public class Anagram{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); 
        int freq[]=new int[26]; 
        String s1=sc.nextLine(); 
        String s2=sc.nextLine(); 
        if (s1.length()!=s2.length()){
            System.out.println("Not anagram ");   
        } 
        for(int i=0;i<s1.length();i++){
            char ch=s1.charAt(i);
            if(ch>='a'&& ch<='z'){
                freq[ch-'a']++;
            }
        } 
        for(int i=0;i<s2.length();i++){
            char ch=s2.charAt(i);
            if(ch>='a'&& ch<='z'){
                freq[ch-'a']--;
            }
        }  
        int count=0;
        for(int i=0;i<26;i++){
            if (freq[i]>0){
                count++; 
            } 
        } 
        if (count==0){
           System.out.println("Anagram");
        } 
        else{
            System.out.println("not a Anagram");
        }
    }
}