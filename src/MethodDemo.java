public class MethodDemo {
    //with return type without arguments
    /*static int addition(){ //definition of method adddition
        Scanner sc = new Scanner(System.in);
        int num1,num2,sum;
        System.out.println("Enter first number :");
        num1=sc.nextInt();
        System.out.println("Enter second number :");
        num2=sc.nextInt();
        sum=num1+num2;
        //System.out.println("The sum is :"+sum);
        return sum;
    }*/
    //with return type and with arguments
    /*static int addition(int a,int b){
        int sum=a+b;
        return sum;
    }*/
    //without return type and with arguments
    /*static void addition(int a,int b){
        int sum = a+b;
        System.out.println("The sum is :"+sum);
    }*/
    /*static void findSquareRoot(int num){
        if(num<0){
            System.out.println("Exit");
            return;
        }
        System.out.println(Math.sqrt(num));
    }*/
    static String greetMessage(){
        boolean isMorning=true;
        if(!isMorning){
            return "Good Morning";
        }
        else{
            return "Hare Krishna";
        }
    }
    public static void main(String[] args) {
        System.out.println(greetMessage());
        //findSquareRoot(-49);
        /*Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number :");
        int num1=sc.nextInt();
        System.out.println("Enter second number :");
        int num2=sc.nextInt();*/
        //addition(num1,num2);
        //System.out.println("The sum is :"+addition(num1,num2));
       //int result = addition();
        //System.out.println("the sum is :"+result);
        //System.out.println("The sum is :"+addition());
        //addition(); //calling the method addition
    }
}
