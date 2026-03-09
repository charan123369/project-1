import java.util.*;
public class Method1{
    static String name;
    static int age;
    static char gender;
    static int m1,m2,m3;
    static int  sum;
    static double avg;
    static double per;
    static void details(){
        Scanner input = new Scanner(System.in);
        System.out.println("Name: ");
        name = input.nextLine();
        System.out.println("Age: ");
        age = input.nextInt();
        System.out.println("Gender: ");
        gender = input.next().charAt(0);
        System.out.println("M1: ");
        m1 = input.nextInt();
        System.out.println("M2: ");
        m2 = input.nextInt();
        System.out.println("M3: ");
        m3 = input.nextInt();
    }
    static void calculate(){

        sum = m1 + m2 + m3;
        avg=sum/3;
        per=((sum/300)*100);
        System.out.println("The calculate was done");
    }
    static void display(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Gender: "+gender);
        System.out.println("M1: "+m1);
        System.out.println("M2: "+m2);
        System.out.println("M3: "+m3);
        System.out.println("Totaol "+sum);
        System.out.println("Avg: "+avg);
        System.out.println("Per: "+per);
    }
    public static void Main(){
        details();
        calculate();
        display();
    }



