// this question was asked in Amazon.

// given a "2 x n" (2 is breadth, n is length) floor and tiles of size "2 x 1", count the number of "ways" to tile the given floor using the "2 x 1" tiles. (A tile can either be placed vertically or horizontally.)

public class tilingProblem {
    public static int tiling(int n){  // 2 x n ... 2 is the fixed breadth, n is length of the floor.

        if(n == 0 || n == 1){  // base case
            return 1;
        }

        // vertical choice
        int fnm1 = tiling(n-1);

        // horizontal choice
        int fnm2 = tiling(n-2);

        int totalWays = fnm1 + fnm2;

        return totalWays;
    }
    public static void main(String[] args) {
        System.out.println(tiling(3));
    }
}


// Think of "2 × n" as 2 rows, n columns — just like how matrices are described (rows × columns).

// 2 is always the vertical side of the rectangle, n is the horizontal side.

// for the tile as well, 2 is always the vertical side of the rectangle, n is the horizontal side. ... hmm

// also, when n = 0, no tile would be placed on the floor, what would also be considered as a way.