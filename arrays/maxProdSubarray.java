// maximum product subarray. leetcode 152


// important:
// - if the array has all positive elements, the answer will be the product of all the elements in the array.
// - if the array has even number of negative elements (rest all positive), then also answer will be the product of all the elements in the array.
// - what we are solving for the optimized solution: if there are odd negatives, we will try to remove 1 of the smaller negatives to make the number of negatives as even. by removing that 1 negative, our answer will either be on it's left (prefix) or on it's right (suffix).
// - and we will just completely ignore zeroes, as multiplication by even one 0 will make the output 0. so as soon as we encounter 0, we make it 1. 



// brute force:  tc: O(n^3) , sc: O(1)

// public class maxProdSubarray{
//     public static void main(String[] args) {
//         int[] arr = {-1, -10, -5, 2};
//         int n = arr.length;

//         int max = Integer.MIN_VALUE;
//         for(int i = 0; i < n; i++){
//             for(int j = i; j < n; j++){
//                 int prod = 1;
//                 for(int k = i; k <= j; k++){
//                     prod *= arr[k];
//                 }
//                 max = Math.max(max , prod);
//             }
//         }

//         System.out.println(max);
//     }
// }















// better:  tc: O(n^2) , sc: O(1)

// public class maxProdSubarray{
//     public static void main(String[] args) {
//         int[] arr = {-1, -10, -5, 2};
//         int n = arr.length;

//         int max = Integer.MIN_VALUE;

//         for(int i = 0; i < n; i++){
//             int prod = 1;
//             for(int j = i; j < n; j++){
//                 prod *= arr[j];
//             }
//             max = Math.max(max , prod);
//         }
//         System.out.println(max);
//     }
// }











// optimized:  tc: O(n) , sc: O(1)

// public class maxProdSubarray{
//     public static void main(String[] args) {
//         int[] arr = {-1, -10, -5, 2};
//         int n = arr.length;

//         int prefix = 1;
//         int suffix = 1;

//         int max = Integer.MIN_VALUE;

//         // Prefix product loop
//         for (int i = 0; i < n; i++) {
//             if (prefix == 0){
//                 prefix = 1;
//             }
//             prefix *= arr[i];
//             max = Math.max(max, prefix);
//         }

//         // Suffix product loop
//         for (int i = n - 1; i >= 0; i--) {
//             if (suffix == 0){
//                 suffix = 1;
//             }
//             suffix *= arr[i];
//             max = Math.max(max, suffix);
//         }

//         System.out.println(max);
//     }
// }












// optimized (use this one in interviews):  tc: O(n) , sc: O(1)

public class maxProdSubarray{
    public static void main(String[] args) {
        int[] arr = {-1,-10,-5,2};
        int n = arr.length;

        int prefix = 1;
        int suffix = 1;

        int max = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++){
            if(prefix == 0){
                prefix = 1;
            }
            if(suffix == 0){
                suffix = 1;
            }
            
            prefix *= arr[i];
            suffix *= arr[n-i-1];

            max = Math.max(max , Math.max(prefix , suffix));
        }
        
        System.out.println(max);
    }
}















// implementation of the Maximum Product Subarray problem...a variation of Kadane's Algorithm for products instead of sums.
// Apna College Sigma 6.0 Course ... live recording 10 (good explanation!)
// update: striver said that this method should not be used in the interview, instead use the above one.

// public class maxProdSubarray{
//     public static void main(String[] args){
//         int[] arr = {-1,-10,-5,2};
//         int max = arr[0];
//         int min = arr[0];
//         int ans = arr[0];

//         for(int i = 1; i < arr.length; i++){  // make sure to start from 1.
//             if(arr[i] < 0){  // if current element is negative, swap max and min.
//                 int temp = max;
//                 max = min;
//                 min = temp;
//             }

//             min = Math.min(min * arr[i] , arr[i]);
//             max = Math.max(max * arr[i] , arr[i]);

//             ans = Math.max(ans , max);
//         }

//         System.out.println(ans);
//     }
// }
