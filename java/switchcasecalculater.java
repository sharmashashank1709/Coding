import java.util.Scanner;

public class switchcasecalculater {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter a number:");
        int a = sc.nextInt();
        System.out.print("Enter b number:");
    
        int b = sc.nextInt();
                System.out.println("Enter choice:1.ADD,2.SUB,3.MUL,4.DIV,5.MOD");

        int Button = sc.nextInt();

        int Addtion;
        Addtion = a+b;
        int  Subtraction;
        Subtraction = a-b;
        int Multiplication;
        Multiplication = a*b;
        int division;
        division = a/b;
        int Modulo;
        Modulo = a%b;
        switch (Button) {
            case 1: System.out.println("Addtion");
            System.out.println(Addtion);
            break;
            case 2: System.out.println("Subtraction");
            System.out.println(Subtraction);
            break;
            case 3: System.out.println("Multiplication");
            System.out.println(Multiplication);
            break;
            case 4: System.out.println("division");
            System.out.println(division);
            break;
            case 5: System.out.println("Modulo");
            System.out.println(Modulo);
            break;
        
            default:System.out.println("invalid Button");
            
        }
    }
    
}
