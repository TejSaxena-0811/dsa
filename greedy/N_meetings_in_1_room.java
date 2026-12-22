package greedy;




// N meetings in 1 room




// tc: O(nlogn) + O(n) , sc: O(n)
import java.util.*;
public class N_meetings_in_1_room {
    public static void main(String[] args){
        int[] start = {0,3,1,5,5,8};
        int[] end = {5,4,2,9,7,9};

        // Store meetings as (end_time, start_time, index)
        List<int[]> meetings = new ArrayList<>();
        for(int i = 0; i < start.length; i++){
            int[] triplet = new int[]{start[i] , end[i] , i+1}; // i+1 for 1-based indexing. so there is no 0th meeting. 1st meeting, 2nd meeting, etc.
            meetings.add(triplet);
        }

        // sort by end_time
        Comparator<int[]> com = new Comparator<int[]>() {
            public int compare(int[] a , int[] b){
                return a[1] - b[1];
            }
        };
        Collections.sort(meetings , com);

        List<Integer> result = new ArrayList<>(); // this array basically stores the order in which the meetings take place. interviewer can ask for this in the end.

        int noOfMeetingsPossible = 0;
        int lastEnd = -1;

        for(int[] m: meetings){
            if(m[0] >= lastEnd){
                result.add(m[2]); // store original index
                noOfMeetingsPossible++;
                lastEnd = m[1]; // update last meeting end time.
            }
        }

        System.out.println(noOfMeetingsPossible);
        for(int num: result){
            System.out.print(num + " ");
        }
    }
}
