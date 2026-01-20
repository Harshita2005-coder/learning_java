import java.util.Scanner;

public class SwapWithoutUsing3rdVariableWithoutUsingArithmaticOperator {
    public static void main(String[] args) {
        int num1,num2;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first num:");
        num1= sc.nextInt();
        System.out.println("Enter the second num :");
        num2= sc.nextInt();
        System.out.println("Before swapping num is:");
        System.out.println("num1="+num1+" num2="+num2);
        num1=num1^num2; // using Bitwise Operator
        num2=num1^num2;
        num1=num1^num2;
        System.out.println("After Swapping num is:");
        System.out.println("num1="+num1+" num2="+num2);
    }
}
