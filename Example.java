import java.util.*;
public class Example{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Insta i=new Insta();
        i.reel("b");
    }
} 
class Insta{ 
    void reel(String song){
        System.out.println(song + " is playing");
    } 
    void reel(String song , int time){
        System.out.println(song+"is playing"+time);
    }
}