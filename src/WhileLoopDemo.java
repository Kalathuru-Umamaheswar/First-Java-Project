import java.util.Scanner;

public class WhileLoopDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number between 1 to 50:");
        int num = sc.nextInt();
        if(num<0 || num>50)
        {
            System.out.println("Invalid Number \n Please enter a valid number");
            num = sc.nextInt();
        }
        System.out.println("You entered "+num+" and this is a valid number");
    }
}
