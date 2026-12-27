// leetcode problem number 31


// in interview, first tell that the brute force (done using recursion, but will take a lot of time...atleast n!), just say solution would be: 1) generate all permutations sorted 2) linear search 3) next index. ... dont solve the brute force, just say this much...and then start with the following code, that is the optimized code:

public class nextPermutation {
    public static int[] reverse(int[] arr , int start , int end){
        int mid = (start + end)/2;
        int k = end;
        for(int i = start; i <= mid; i++){
            int temp = arr[i];
            arr[i] = arr[k];
            arr[k] = temp;
            k--;
        }
        return arr;
    }
    public static void main(String[] args) {
        // int[] arr = {1,2,3};
        int[] arr = {1,3,5,4,2};
        int n = arr.length;
        int piv = -1;
        for(int i = n-2; i >= 0; i--){
            if(arr[i] < arr[i+1]){
                piv = i;
                break;
            }
        }
        
        if(piv == -1){
            reverse(arr , 0 , n-1);
        }
        else{
            for(int i = n-1; i > piv; i--){
                if(arr[i] > arr[piv]){  // finding the smallest element greater than pivot from the right.
                    int temp = arr[i];
                    arr[i] = arr[piv];
                    arr[piv] = temp;
                    break;
                }
            }
            
            reverse(arr , piv+1 , n-1);
        }
        
        for(int i = 0; i < n; i++){
            System.out.print(arr[i] + " ");
        }
    }
}