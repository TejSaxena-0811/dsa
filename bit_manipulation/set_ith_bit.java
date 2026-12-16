// notes

public class set_ith_bit {
    public static void main(String[] args){
        int n = 10;
        int i = 2;

        int bitmask = 1<<i;
        System.out.println(n | bitmask);
    }
}
