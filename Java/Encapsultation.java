import java.util.Scanner;

public class Encapsultation{

    private int age = 18;
    public int getAge(){
        return age;
    }

    public void setAge(int age){
        this.age = age;
    }
    // public void calculateBill(double amount, int discountPercent()){

    // }

    public static void main(String[] args){
        Encapsultation es = new Encapsultation();
        es.setAge(19);

        System.out.println(es.getAge());
    //     Test t = new Test();
    //     double amount;
    //     int percent;

    //     Scanner sc = new Scanner(System.in);

    //     System.out.println("Enter amount: ");
    //     amount = sc.nextDouble();

    //     System.out.println("Enter discount price: ");
    //     percent = sc.nextInt();

    //     t.calculateBill(amount, percent);
    }
}