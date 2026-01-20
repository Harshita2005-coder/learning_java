import java.util.Scanner;

public class CheckNumIsPowerOfTwo {
    public static void main(String[] args) {
        int num;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the num is:");
        num = sc.nextInt();
        if((num & (num-1))==0){ // here if num = 6(0110) ,then num-1=5(0101)  here AND of num and (num-1) is 1 and 1!=0 so it is false for 6 and we say 6 is not a power of 2
            System.out.println(+num+ " is a power of 2");
        }
        else{
            System.out.println(+num+" is not a power of 2");
        }
    }
}
