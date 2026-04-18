import java.util.Scanner;

public class SwitchDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        final int a=1,b=2;
        System.out.println("Enter choice between (1-7):");
        choice = sc.nextInt();
        switch(choice){
            case a:
                System.out.println("Monday");
                break;
            case b:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}
