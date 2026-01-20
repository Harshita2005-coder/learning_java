import java.util.Scanner;

public class EvenOrOddUsingBitwiseOperator {
    public static void main(String[] args) {
        int num;
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter number:");
        num=sc.nextInt();
        if((num&1)==0){  // here if we give num=6(0110) here rightmost position is 0 and AND of 0 and 1 is always 0 so for the even num this condition is true
            System.out.println("It is a Even num");
        }
        else{
            System.out.println("It is a Odd num");
        }
    }
}
