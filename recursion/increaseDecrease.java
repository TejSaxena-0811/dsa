// package dsa.recursion;

public class increaseDecrease {
    
    public static void printIncrease(int n){
        if(n == 1){
            System.out.println(n);
            return;
        }
        printIncrease(n-1);
        System.out.println(n);
    }


    public static void printDecreasing(int n){
        if(n == 1){
            System.out.println(n);
            return;
        }
        System.out.println(n);
        printDecreasing(n-1);
    }


    public static void main(String[] args){
        int n = 10;
        // printDecreasing(n);
        printIncrease(n);
    }
}
