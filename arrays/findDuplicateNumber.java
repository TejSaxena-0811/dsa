// find the duplicate number
// leetcode 287


// brute force: (tc: O(n^2) , sc:O(1))
// public class findDuplicateNumber{
//     public static void main(String[] args){
//         int[] arr = {1,3,4,2,2};
//         int n = arr.length;

//         int ans = -1;
//         for(int i = 0; i < n; i++){
//             for(int j = i + 1; j < n; j++){
//                 if(arr[i] == arr[j]){
//                     ans = arr[i];
//                     break;
//                 }
//             }
//         }
//         System.out.println(ans);
//     }
// }





// better: (tc: O(nlogn) , sc: O(1))
// import java.util.*;
// public class findDuplicateNumber{
//     public static void main(String[] args) {
//         int[] arr = {1,3,4,2,2};
//         int n = arr.length;
//         Arrays.sort(arr);
//         int ans = -1;
//         for(int i = 0; i < n; i++){
//             if(arr[i] == arr[i+1]){
//                 ans = arr[i];
//                 break;
//             }
//         }
//         System.out.println(ans);
//     }
// }





// better: (tc: O(n) , sc: O(n))
// import java.util.*;
// public class findDuplicateNumber{
//     public static void main(String[] args) {
//         int[] arr = {1,3,4,2,2};
//         int n = arr.length;
//         HashMap<Integer , Integer> hash = new HashMap<>();
//         for(int i = 0; i < n; i++){
//             if(hash.containsKey(arr[i])){
//                 hash.put(arr[i] , hash.get(arr[i])+1);
//             }
//             else{
//                 hash.put(arr[i] , 1);
//             }
//         }

//         for(Map.Entry<Integer,Integer> entry: hash.entrySet()){
//             if(entry.getValue() > 1){
//                 System.out.println(entry.getKey());
//                 break;
//             }
//         }
//     }
// }








// floyd's tortoise and hare cycle detection:

// optimized: (linked list loop (cycle) technique) , (tc: O(n) , sc:O(1))
// do the dry run to properly understand
public class findDuplicateNumber{
    public static void main(String[] args){
        int[] arr = {1,3,4,2,2};

        // phase 1: detect cycle
        int slow = arr[0]; int fast = arr[0];
        do{
            slow = arr[slow];
            fast = arr[arr[fast]];
        }while(slow != fast);

        // phase 2: find entry point, that will also be the duplicate element.
        slow = arr[0];
        while(slow != fast){
            slow = arr[slow];
            fast = arr[fast];
        }

        System.out.println(slow);
    }
}