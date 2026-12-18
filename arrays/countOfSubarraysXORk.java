// Count of subarrays with given XOR  as k.


// brute:  tc: O(n^3)

// public class countOfSubarraysXORk {
//     public static void main(String[] args) {
//         int[] arr = {4, 2, 2, 6, 4};
//         int k = 6;
//         int n = arr.length;
        
//         int count = 0;
//         for(int i = 0; i < n; i++){
//             for(int j = i; j < n; j++){
//                 int xor = 0;
//                 for(int m = i; m <= j; m++){
//                     xor ^= arr[m];
//                 }
//                 if(xor == k){
//                     count++;
//                 }
//             }
//         }
//         System.out.println(count);
//     }
// }









// better:  tc: O(n^2)

// public class countOfSubarraysXORk {
//     public static void main(String[] args) {
//         int[] arr = {4, 2, 2, 6, 4};
//         int k = 6;
//         int n = arr.length;
        
//         int count = 0;
//         for(int i = 0; i < n; i++){
//             int xor = 0;
//             for(int j = i; j < n; j++){
//                 xor ^= arr[j];
//                 if(xor == k){
//                     count++;
//                 }
//             }
//         }
//         System.out.println(count);
//     }
// }









// optimized:  tc: O(n) , sc: O(n)

import java.util.*;
public class countOfSubarraysXORk{
    public static void main(String[] args) {
        int[] arr = {4, 2, 2, 6, 4};
        int k = 6;

        int n = arr.length;

        int xor = 0;  // prefixXOR
        int count = 0;

        HashMap<Integer,Integer> hash = new HashMap<>();

        for(int i = 0; i < n; i++){
            xor ^= arr[i];
            if(xor == k){
                count++;
            }

            int val = xor ^ k;
            // If (prefixXOR[j] ^ prefixXOR[i] == k)
            // Then: prefixXOR[i] == prefixXOR[j] ^ k

            if(hash.containsKey(val)){
                count += hash.get(val);
            }

            if(hash.containsKey(xor)){
                hash.put(xor , hash.get(xor)+1);
            }
            else{
                hash.put(xor , 1);
            }
        }

        System.out.println(count);
    }
}