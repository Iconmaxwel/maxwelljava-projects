import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = input.nextLine();
        System.out.println("Enter age= ");
        String age = input.nextLine();


        System.out.println("Hello " + name + ", You are the Best trader!");

        input.close();
    }
}