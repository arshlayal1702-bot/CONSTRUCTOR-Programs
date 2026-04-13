//Student details using constructor
public class student {
    String name= "Arsh";
    String registration_number = "25BCAN0175";
    student(){
        System.out.println("Name is "+name);
        System.out.println("Registration Number is "+registration_number);
    }
    public static void main(String[] args) {
        student s = new student();
    }
}
