// notes

public class clear_ith_bit {
    public static void main(String[] args){
        int n = 10;
        int i = 1;

        int bitmask = 1<<i;
        int notOfBitmask = ~bitmask;

        System.out.println(n & notOfBitmask);
    }
}
