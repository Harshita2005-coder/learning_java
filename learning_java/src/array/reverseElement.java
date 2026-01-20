package array;

public class reverseElement {
    public static void reverse(int numbers[]){
        int first = 0, last = numbers.length-1;
        if(first<last){
            int temp = last;
            last = first;
            first = temp;
            first++;
            last--;
        }


    }

}
