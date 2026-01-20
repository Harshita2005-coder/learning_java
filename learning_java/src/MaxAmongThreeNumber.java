import java.util.Scanner;

public class MaxAmongThreeNumber {
    public static void main(String[] args) {
        int a,b,c;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number:");
        a = sc.nextInt();
        System.out.println("Enter second number:");
        b = sc.nextInt();
        System.out.println("Enter Third number:");
        c = sc.nextInt();
        int max = a>b?(a>c?a:c):(b>c?b:c);
        System.out.println("Max number among three number is :" +max);
    }
}
