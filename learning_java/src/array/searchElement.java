package array;

import java.util.Scanner;

public class searchElement {
    public static void main(String[] args){
        int array[] = new int[5];
        Scanner sc = new Scanner(System.in);
        System.out.println("Array elements are :");
        for(int i =0; i<array.length;i++){
            array[i] = sc.nextInt();

        }
        System.out.println();
        System.out.println("Enter searching element:");
        int temp =sc.nextInt();
        boolean found = false;
        for(int i =0;i<array.length;i++){
            if(temp == array[i]){
                found = true;
                break;
            }

        }
        if(found){
            System.out.println("element is found");
        }
        else{
            System.out.println("element cannot found ");
        }

    }
}
