public class studentparameterized {
    String name;
    String registration_no;
    studentparameterized(String n, String r){
        name = n;
        registration_no = r;
        System.out.println("Name is "+name);
        System.out.println("Registration Number is "+registration_no);
    }
    public static void main(String args[]){
        studentparameterized s = new studentparameterized("Arsh Kumar", "25BCAN0175");
    }
}
