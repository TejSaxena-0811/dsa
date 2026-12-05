// reverse an array using recursion.


import java.util.Arrays;
public class reverseAnArray {
    public static void reverse(int[] arr , int i){
        int n = arr.length;
        if(i >= n/2){  // base case
            System.out.println(Arrays.toString(arr));
            return;
        }
        // instead of this, can also use 2 pointers for swapping:
        int temp = arr[i];
        arr[i] = arr[n-i-1];
        arr[n-i-1] = temp;

        reverse(arr , i+1);
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        reverse(arr , 0);
    }
}
