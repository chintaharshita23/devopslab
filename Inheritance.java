import java.util.*; 
public class Inheritance{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); 
        Car c=new Car();
        c.set("kn","black",2000);
        c.seats(1);  
        System.out.println(c.calculate(3));
    }
} 
class Vehicle{
    String name;
    String brand;
    int rent; 
    Vehicle(String name,String brand,int rent){
          this.name=name;
          this.brand=brand;
          this.rent=rent;
    } 
    int calculate(int days){
        return rent*days;
    }
} 
class Car extends Vehicle{
    int seat;  
    Car(String name,String brand,int rent,int seat){
        super(name,brand,rent);
        this.seat=seat;
    } 
    int calculate(int days){
          return (rent+100)*days;
    }
} 
class Bike extends Vehicle{
    int helmet; 
    void helmet(int helmet){
        this.helmet=helmet;
    } 
    int calculate(int days){
        return (rent+200)*days;
    }
}