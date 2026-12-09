// print spiral
// using 2D arrays.
// this question was asked in google, microsoft, adobe, apple.


// public class printSpiral {
//     public static void main(String[] args) {
//         int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
//         int n = arr.length;
//         int m = arr[0].length;
        
//         int left = 0;
//         int right = m-1;
//         int top = 0;
//         int bottom = n-1;
        
//         while(left <= right && top <= bottom){
//             for(int i = left; i <= right; i++){
//                 System.out.print(arr[top][i] + " ");
//             }
//             top++;
            
//             for(int i = top; i <= bottom; i++){
//                 System.out.print(arr[i][right] + " ");
//             }
//             right--;
            
            
//             // the following 2 conditional statements are being used to deal with the edge case that if a 2d array is given which only has 1 row in it.
//             if(top <= bottom){
//                 for(int i = right; i >= left; i--){
//                     System.out.print(arr[bottom][i] + " ");
//                 }
//                 bottom--;
//             }

//             if(left <= right){
//                 for(int i = bottom; i >= top; i--){
//                     System.out.print(arr[i][left] + " ");
//                 }
//                 left++;
//             }
//         }
//     }
// }













public class printSpiral {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
        int n = arr.length;
        int m = arr[0].length;
        
        int left = 0;
        int right = m-1;
        int top = 0;
        int bottom = n-1;
        
        while(left <= right && top <= bottom){
            for(int i = left; i <= right; i++){
                System.out.print(arr[top][i] + " ");
            }
            top++;
            
            for(int i = top; i <= bottom; i++){
                System.out.print(arr[i][right] + " ");
            }
            right--;
            
            
            // the following 2 conditional statements are being used to deal with the edge case that if a 2d array is given which only has 1 row in it.
            for(int i = right; i >= left; i--){
                System.out.print(arr[bottom][i] + " ");
            }
            bottom--;

            for(int i = bottom; i >= top; i--){
                System.out.print(arr[i][left] + " ");
            }
            left++;
        }
    }
}