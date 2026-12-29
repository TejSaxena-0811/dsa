// 3sum: leetcode 15



// brute force: tc: O(n^3) , sc: O(n)

// import java.util.*;
// public class threeSum{
//     public static void main(String[] args) {
//         int[] arr = {2, -2, 0, 3, -3, 5};
//         // int[] arr = { -1, 0, 1, 2, -1, -4};
//         int n = arr.length;

//         Set<List<Integer>> result = new HashSet<>();

//         for(int i = 0; i < n; i++){
//             for(int j = i+1; j < n; j++){
//                 for(int k = j+1; k < n; k++){
//                     if(arr[i] + arr[j] + arr[k] == 0){
//                         List<Integer> triplet = Arrays.asList(arr[i] , arr[j] , arr[k]);
//                         Collections.sort(triplet);
//                         result.add(triplet);
//                     }
//                 }
//             }
//         }

//         for(List<Integer> i: result){
//             System.out.println(i);
//         }
//     }
// }







// better:

// import java.util.*;
// public class threeSum{
//     public static void main(String[] args) {
//         int[] arr = {2, -2, 0, 3, -3, 5};
//         int n = arr.length;

//         Set<List<Integer>> res = new HashSet<>();

//         for(int i = 0; i < n; i++){
//             Set<Integer> set = new HashSet<>();
//             for(int j = i+1; j < n; j++){
//                 int third = -(arr[i] + arr[j]); // here target is 0, if target was something like 5 or something else, then: third = target - (arr[i] + arr[j])
//                 if(set.contains(third)){
//                     List<Integer> val = Arrays.asList(arr[i] , arr[j] , third);
//                     // val.sort(null);
//                     Collections.sort(val);
//                     res.add(val);
//                 }
//                 set.add(arr[j]);
//             }
//         }

//         for(List<Integer> i: res){
//             System.out.println(i);
//         }

//         // List<List<Integer>> ans = new ArrayList<>(res);
//         // return ans;
//     }
// }











// optimized (2-pointer approach):  tc: O(nlogn) + O(n^2) = O(n^2) , sc: O(k), k is the number of triplets found.

import java.util.*;
public class threeSum{
    public static void main(String[] args) {
        int[] arr = {0, -2, 2, -1, 2, 0, -1, 2, -2, 0, -2, -1, 2};
        int n = arr.length;

        Arrays.sort(arr);

        List<List<Integer>> res = new ArrayList<>();

        // i stays fixed. j moves forward. k moves backwards...eventually i moves forward too.
        for(int i = 0; i < n; i++){  // i = low
            if(i > 0 && arr[i] == arr[i-1]){
                continue;
            }

            int j = i+1;  // j = mid
            int k = n-1;  // k = high

            while(j < k){
                int sum = arr[i] + arr[j] + arr[k];
                if(sum == 0){
                    List<Integer> lst = Arrays.asList(arr[i] , arr[j] , arr[k]);
                    res.add(lst);
                    j++; k--;

                    while(j < k && arr[j] == arr[j-1]){j++;}
                    while(j < k && arr[k] == arr[k+1]){k--;}
                }
                else if(sum < 0){
                    j++;
                }
                else if(sum > 0){
                    k--;
                }
            }
        }

        for(List<Integer> i: res){
            System.out.println(i);
        }
    }
}