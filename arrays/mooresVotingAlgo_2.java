// at max, the number of elements that would have a count greater than n/3 would be 2.



// brute force:  tc: O(n^2) , sc: O(1) [sc is O(1) and not O(n) because the storage array size is constant.]

// import java.util.*;
// public class mooresVotingAlgo_2{
//     public static void main(String[] args) {
//         int[] arr = {1,2,1,1,3,2,2};
//         // int[] arr = {3,2,3};
//         int n = arr.length;
        
//         ArrayList<Integer> result = new ArrayList<>();

//         for(int i = 0; i < n; i++){
//             int count = 0;
//             for(int j = 0; j < n; j++){
//                 if(arr[j] == arr[i]){
//                     count++;
//                 }
//             }
//             if(count > n/3 && !result.contains(arr[i])){
//                 result.add(arr[i]);
//                 if(result.size() == 2){
//                     break;
//                 }
//             }
//         }
//         System.out.println(result);
//     }
// }







// better (using hashmap):  tc: O(n) , sc: O(n)

// import java.util.*;
// public class mooresVotingAlgo_2{
//     public static void main(String[] args) {
//         int[] arr = {1,2,1,1,3,2,2};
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
        
//         for(Map.Entry<Integer,Integer> e: hash.entrySet()){
//             if(e.getValue() > n/3){
//                 System.out.print(e.getKey() + " ");
//             }
//         }
//     }
// }










// Boyer-Moore Voting Algorithm

// optimized: tc: O(n) , sc: O(1)

public class mooresVotingAlgo_2{
    public static void main(String[] args) {
        int[] arr = {1,2,1,1,3,2,2};
        // int[] arr = {3,2,3};
        // int[] arr = {1,1,1,3,3,3,2,2,2,2};
        int n = arr.length;
        
        // here it is important to intialize el1 and el2 as -infinity, and not as 0. To deal with the edge case that if the input array is [0,0,0].
        int count1 = 0; int el1 = Integer.MIN_VALUE;
        int count2 = 0; int el2 = Integer.MIN_VALUE;
        // 2 elements and 2 counts are taken because, at max there can be only 2 elements in an array that have their frequency greater than n/3.
        
        // candidate(s) selection:
        for(int i = 0; i < n; i++){
            if(count1 == 0 && arr[i] != el2){ // the second condition is used to prevent both candidates from becoming the same value.
                count1 = 1;
                el1 = arr[i];
            }
            else if(count2 == 0 && arr[i] != el1){
                count2 = 1;
                el2 = arr[i];
            }
            else if(arr[i] == el1){
                count1++;
            }
            else if(arr[i] == el2){
                count2++;
            }
            else{
                count1--; count2--;
            }
        }
        
        // verification
        count1 = 0; count2 = 0;
        for(int i = 0; i < n; i++){
            if(arr[i] == el1){
                count1++;
            }
            if(arr[i] == el2){
                count2++;
            }
        }
        
        if(count1 > n/3){
            System.out.print(el1 + " ");
        }
        if(count2 > n/3){
            System.out.println(el2);
        }
    }
}
