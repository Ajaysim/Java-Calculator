
import java.util.Scanner;

public class calculator{
    public static void main(String[] args) {
        System.out.println("=====Basic Calculator:======");
        double num1;
        double num2;
        char operator;
        double result;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enetr first Number:");
         num1=sc.nextDouble();
        System.out.println("Enetr operator:");
         operator=sc.next().charAt(0);
         System.out.println("Enetr Second Number");
         num2=sc.nextDouble();
          switch(operator){
         case '+':  
        result = num1 + num2;
        System.out.println("Sum is:"+ result);
        break;

        case '-':
        result =num1-num2;
        System.out.println("Subtract is:"+ result);
        break;

        case '*':
        result =num1*num2;
        System.out.println("Multiolication is:"+ result);
        break;

        case '/':
        if (num2 != 0 && num1!=0) {
                    result = num1 / num2;
                    System.out.println("Result: " + result);
                } else {
                    System.out.println("Error: Division by zero!");
                }
                break;

            default:
                System.out.println("Invalid operator!");

         }

        
         sc.close();
        
    }
}