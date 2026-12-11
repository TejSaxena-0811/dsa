// this question was asked in google and amazon.

// set bit = 1
//clear bit = 0

public class count_set_bits {
    public static void main(String[] args){
        int n = 10;  // ten...it is 1010 in binary.
        int count = 0;

        while(n > 0){
            if((n & 1) != 0){  // checked LSB here.
                count++;
            }
            n = n >> 1;  // increment/decrement.
        }

        System.out.println(count);
    }
}
