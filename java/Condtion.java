import java.util.Scanner;

public class Condtion {
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter number a:");
        int a = sc.nextInt();
        System.out.print("Enter number b:5");
        int b = sc.nextInt();
        if(a == b){
            System.out.println("Equal");

        }else if(a>b){
                System.out.println("a is greater");
            }else{
                System.out.println("a is lesser");
            }
        }
    
    }
