package greedy;




// fractional knapsack



// easy




import java.util.*;
public class fractionalKnapsack {
    public static double fracKnap(int[] values , int[] weight , int capacity){
        int n = values.length;

        List<int[]> grouped = new ArrayList<>();
        for(int i = 0; i < n; i++){
            int[] group = new int[]{values[i] , weight[i]};
            grouped.add(group);
        }

        Comparator<int[]> com = new Comparator<int[]>(){  // the highest value of value/weight will be on top. (unitary method)
            public int compare(int[] a , int[] b){
                double r1 = (double) a[0] / a[1];
                double r2 = (double) b[0] / b[1];
                return Double.compare(r2 , r1);
            }
        };

        Collections.sort(grouped , com);  // [[60 , 10] , [100 , 20] , [200 , 50] , [100 , 50]]
        
        double totalPossibleValue = 0;
        int i = 0;

        while(capacity > 0){
            int currValue = grouped.get(i)[0];
            int currWeight = grouped.get(i)[1];

            if(capacity >= currWeight){
                totalPossibleValue += currValue;
                capacity -= currWeight;
            }
            else{
                totalPossibleValue += ((double)currValue / currWeight * capacity);
                capacity -= capacity; // capacity becomes 0, so loop ends.
            }
            i++;
        }

        return totalPossibleValue;
    }
    public static void main(String[] args) {
        int[] values = {100 , 60 , 100 , 200};
        int[] weight = {20 , 10 , 50 , 50};
        int capacity = 90;

        double totalPossibleValue = fracKnap(values , weight , capacity);
        System.out.println(totalPossibleValue);
    }
}
