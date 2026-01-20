package array;

import java.util.Scanner;

public class Arraysum {
    public static void main(String[] args){
        int sum=0;
        int array[] = new int[5];
        Scanner sc = new Scanner(System.in);
        System.out.println("enter elements :");
        for(int i = 0; i< array.length; i++){
            array[i] = sc.nextInt();
            sum+=array[i];
        }
        System.out.println(" sum of array is :"+sum);
    }
}
