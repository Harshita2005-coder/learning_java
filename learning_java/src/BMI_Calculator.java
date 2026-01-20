import java.util.Scanner;

public class BMI_Calculator {
    public static void main(String[] args) {
        double weight,hight;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the weight(in kg):");
        weight=sc.nextDouble();
        System.out.println("Enter the hight(in meter):");
        hight = sc.nextDouble();
        double BMI = weight/(hight*hight);
        System.out.println("Your BMI is:"+BMI);
    }
}
