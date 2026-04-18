import java.util.Scanner;

public class TwoDArrayIntro {
    public static void main(String[] args) {
        /*int[][] myArray=new int[2][];
        myArray[0]=new int[3];
        myArray[1]=new int[4];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter elements of myArray :");
        for(int i=0;i<myArray.length;i++){
            for(int j=0;j<myArray[i].length;j++){
                System.out.println("Element["+i+"]["+j+"]: ");
                myArray[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<myArray.length;i++){
            for(int j=0;j<myArray[i].length;j++){
                System.out.print(myArray[i][j]+" ");
            }
            System.out.println();
        } */
       /* int[][] myArray=new int[2][3];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter elements of myArray :");
        for(int i=0;i<myArray.length;i++){
            for(int j=0;j<myArray[i].length;j++){
                System.out.println("Element["+i+"]["+j+"]:");
                myArray[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<myArray.length;i++){
            for(int j=0;j<myArray[i].length;j++){

                System.out.print(myArray[i][j]+" ");
            }
            System.out.println();
        } */
        /*int[][] myArray = new int[3][];
        myArray[0]=new int[3];
        myArray[1]=new int[4];
        myArray[2]=new int[4];
        myArray[0][0]=1;
        myArray[2][3]=5;
        System.out.println(myArray[0][0]);
        System.out.println(myArray[2][3]); */
        /*int[][] myArray = new int[][] { {1,2,3},{4,5,6} };
        myArray[1][2]=7;
        System.out.println(myArray[1][2]); */
        //FIrst way to initialize 2D array
        /*int[][] myArray = new int[2][3];
        myArray[0][0]=4;
        myArray[0][1]=5;
        myArray[0][2]=6;
        myArray[1][0]=7;
        myArray[1][1]=8;
        myArray[1][2]=9;

        System.out.print(myArray[0][0]);
        System.out.print(myArray[0][1]);
        System.out.print(myArray[0][2]);
        System.out.print(myArray[1][0]);
        System.out.print(myArray[1][1]);
        System.out.print(myArray[1][2]); */
        //second way to initialize 2D array
        /*int[][] myArray = new int[][] { {1,2,3},{4,5,6} };
        System.out.println(myArray[1][1]); */
        //third way to initialize 2D array
        /*int[][] myArray = { {1,2,3},{4,5,6} };
        System.out.println(myArray[0][1]); */
        /*Employee[][] employees=new Employee[2][3];
        employees[0][0]=new Employee();
        employees[0][0].empName="Ravi";
        employees[0][0].empId=100;
        employees[0][0].displayInfo();
        employees[0][1]=new Employee();
        employees[0][1].empName="Tarun";
        employees[0][1].empId=102;
        employees[0][1].displayInfo(); */
        int[][] myArray=new int[2][];
        myArray[0]=new int[3];
        myArray[1]=new int[4];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter ellemnts of myArray :");
        for(int i=0;i< myArray.length;i++){
            for(int j=0;j<myArray[i].length;j++){
                System.out.println("Element["+i+"]["+j+"]:");
                myArray[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i< myArray.length;i++){
            for(int j=0;j<myArray[i].length;j++){
                System.out.print(myArray[i][j]+" ");
            }
            System.out.println();
        }
    }
}
/*class Employee{
    String empName;
    int empId;
    void displayInfo(){
        System.out.println("Name : "+empName+" EmpId "+empId);
    }
}*/
