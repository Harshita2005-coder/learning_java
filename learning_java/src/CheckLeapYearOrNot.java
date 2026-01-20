import java.util.Scanner;

public class CheckLeapYearOrNot {
    public static void main(String[] args) {
        int Year;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the year  you want to check");
         Year = sc.nextInt();
         if((Year%4==0 && Year%100!=0) || (Year%400 == 0)){
            System.out.println(+Year + " is a Leapyear");
        }
         else{
             System.out.println(+Year + " is not a Leapyear");
         }
    }
}
