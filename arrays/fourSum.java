// 4sum (leetcode 18):


// brute:  tc: O(n^4)

// import java.util.*;
// public class fourSum {
//     public static void main(String[] args) {
//         int[] arr = {1,0,-1,0,-2,2};
//         int target = 0;
//         int n = arr.length;

//         Set<List<Integer>> res = new HashSet<>();

//         for(int i = 0; i < n; i++){
//             for(int j = i+1; j < n; j++){
//                 for(int k = j+1; k < n; k++){
//                     for(int m = k+1; m < n; m++){
//                         long sum = arr[i];
//                         sum += arr[j];
//                         sum += arr[k];
//                         sum += arr[m];

//                         if(sum == target){
//                             List<Integer> lst = Arrays.asList(arr[i],arr[j],arr[k],arr[m]);
//                             Collections.sort(lst);
//                             res.add(lst);
//                         }
//                     }
//                 }
//             }
//         }

//         for(List<Integer> i: res){
//             System.out.println(i);
//         }
//     }
// }









// optimized (2-pointer approach):  tc: O(n^3) , sc: O(k), where k is the number of unique quadruplets.

import java.util.*;
public class fourSum{
    public static void main(String[] args) {
        int[] arr = {1,0,-1,0,-2,2};
        int target = 0;
        int n = arr.length;

        Arrays.sort(arr);

        List<List<Integer>> res = new ArrayList<>();

        for(int i = 0; i < n; i++){
            if(i > 0 && arr[i] == arr[i-1]){continue;}
            for(int j = i+1; j < n; j++){
                if(j > i+1 && arr[j] == arr[j-1]){continue;}
                
                int k = j+1;
                int m = n-1;

                while(k < m){
                    long sum = arr[i];
                    sum += arr[j];
                    sum += arr[k];
                    sum += arr[m];

                    if(sum == target){
                        List<Integer> lst = Arrays.asList(arr[i],arr[j],arr[k],arr[m]);
                        res.add(lst);
                        k++;
                        m--;

                        while(k < m && arr[k] == arr[k-1]){k++;}
                        while(k < m && arr[m] == arr[m+1]){m--;}
                    }
                    else if(sum < target){
                        k++;
                    }
                    else if(sum > target){
                        m--;
                    }
                }
            }
        }

        for(List<Integer> i: res){
            System.out.println(i);
        }
    }
}