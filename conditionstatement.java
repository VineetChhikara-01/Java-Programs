
import java.util.*;

public class conditionstatement{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a,b;
        System.out.print("Enter the first number:");
        a=sc.nextInt();
        System.out.print("Enter the second number:");
        b = sc.nextInt();
        System.out.print("Select the opertor (+,-,*,/,%) :");
        String operator = sc.next();

        switch(operator){
            case "+": System.out.println("Addition: "+(a+b));
            break;
            case "-": System.out.println("Subtraction: "+(a-b));
            break;
            case "*": System.out.println("Multiplication: "+(a*b));
            break;
            case "/": System.out.println("Division: "+(a/b));
            break;
            case "%": System.out.println("Modulus :"+(a%b));
            break;
            default: System.out.println("Invalid Operator");
        }
        sc.close();
    }
}