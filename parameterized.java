//parameterized constructor
import java.util.Scanner;
public class parameterized {
    String name;
    parameterized(String n){
        name =n;
        System.out.println("My name is "+name);
    }  
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the name = ");
        String naam = sc.nextLine();
        parameterized p = new parameterized(naam);
    }
}
