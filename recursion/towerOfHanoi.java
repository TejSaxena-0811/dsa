// watch this great video by Apna College if still confused: https://www.youtube.com/watch?v=u-HgzgYe8KA 

public class towerOfHanoi {
    public static void hanoi(int n , String src , String helper, String dest){
        if(n == 1){  // base case
            System.out.println("transfer disk " + n + " from " + src + " to " + dest);
            return;
        }

        // transfer top n-1 disks from source to helper, using destination as "helper".
        hanoi(n-1 , src , dest , helper);

        // now transfer the nth disk from source to destination directly.
        System.out.println("transfer disk " + n + " from " + src + " to " + dest);

        // transfer n-1 from helper to destination, using source as "helper".
        hanoi(n-1 , helper , src , dest);

    }
    public static void main(String[] args) {
        int n = 2;
        hanoi(n , "S" , "H" , "D");
    }
}

// these are the 3 towers S, H and D:
// S ---> src ---> source
// H ---> helper
// D ---> dest ---> destination

// S is the 1st tower, H is the middle tower, D is the final tower.

// time complexity: O(2^n);