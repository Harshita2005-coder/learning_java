import java.util.Scanner;

public class EqualityCheckUsingBitwiseOperator {
    public static void main(String[] args) {
        int num1 ,num2;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first num:");
        num1 = sc.nextInt();
        System.out.println("Enter second num:");
        num2 = sc.nextInt();
        if((num1^num2)==0){
            System.out.println(" num1 and num2 is same");
        }
        else{
            System.out.println("num1 and num2 is not same");
        }
    }
}
