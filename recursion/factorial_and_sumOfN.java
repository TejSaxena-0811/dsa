// package dsa.recursion;

public class factorial_and_sumOfN{  // recursion || sum of first N natural numbers.

    public static int fact(int n){
        if(n == 0){
            return 1;
        }
        int f = fact(n-1);
        return n * f;
    }


    public static int sum(int n){
        if(n == 1){
            return n;
        }
        int s = sum(n-1);  // it can be said like this: if we get the sum till n-1, then we just have to add n to it and we will get out answer...this type of analogy can be done for all recursion related problems.
        return n + s;

    }
    public static void main(String[] args) {
        int n = 5;
        // System.out.println(fact(n));
        System.out.println(sum(n));
    }
}
