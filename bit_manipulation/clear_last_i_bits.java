public class clear_last_i_bits {
    public static void main(String[] args){
        int n = 15;
        int i = 2;

        int bitmask = (~0)<<i;
        
        System.out.println(n & bitmask);
    }
}
