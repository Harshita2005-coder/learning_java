package array;

import java.util.Scanner;

public class largestNumber {
    public static void main(String[] args) {

        int max = Integer.MIN_VALUE;
        Scanner sc = new Scanner(System.in);
        int[] array = new int[5];

        for (int i = 0; i < array.length; i++) {

            int pos = i + 1;
            String suffix;

            if (pos == 1) {
                suffix = "st";
            } else if (pos == 2) {
                suffix = "nd";
            } else if (pos == 3) {
                suffix = "rd";
            } else {
                suffix = "th";
            }

            System.out.print(pos + suffix + " element is: ");
            array[i] = sc.nextInt();

            if (max < array[i]) {
                max = array[i];
            }
        }

        System.out.println("The max element of array is: " + max);
        sc.close();
    }
}
