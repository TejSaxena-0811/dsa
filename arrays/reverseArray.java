// public class reverseArray {  // tc = O(n), sc = O(n)
//     public static void main(String[] args) {
//         int[] arr = {1,4,6,7,8,9};
//         int[] woah = new int[arr.length];
//         int j = 0;
//         for(int i = arr.length-1; i >= 0; i--){
//             woah[j] = arr[i];
//             j++;
//         }
        
//         for(int i = 0; i < woah.length; i++){
//             System.out.print(woah[i] + " ");
//         }
//     }
// }





// // optimized:  (saves space)  // tc = O(n), sc = O(1)
// public class reverseArray{
//     public static void main(String[] args){
//         int[] arr = {1,4,6,7,8,9};
//         int left = 0, right = arr.length - 1;
//         while (left < right) {
//             int temp = arr[left];
//             arr[left] = arr[right];
//             arr[right] = temp;
//             left++;
//             right--;
//         }

//         for (int i = 0; i < arr.length; i++) {
//             System.out.print(arr[i] + " ");
//         }
//     }
// }






// similar better optimized: (saves space)  // tc = O(n), sc = O(1)
public class reverseArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int k = arr.length-1;
        for(int i = 0; i < arr.length/2; i++){
            int temp = arr[i];
            arr[i] = arr[k];
            arr[k] = temp;
            k--;
        }
        
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}