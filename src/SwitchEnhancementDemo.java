public class SwitchEnhancementDemo {
     static String dayOfWeek(String day){
        switch(day){
            case "Monday":
            case "Tuesday":
            case "Wednesday":
            case "Thursday":
            case "Friday":
                return "weekday";
            case "Saturday":
            case "Sunday":
                return "weekend";
            default:
                return "Invalid day";
        }
    }
    public static void main(String[] args) {
        String result = dayOfWeek("Sunday");
        System.out.println(result);
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter number(1-7): ");
//        int dayNumber = sc.nextInt();
//        switch (dayNumber){
//            case 1,2,3,4,5 -> System.out.println("Weekday");
//            case 6,7 -> System.out.println("Weekend");
//            default -> System.out.println("Invalid day number");

    }
}
