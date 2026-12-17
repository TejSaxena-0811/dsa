// important ... done better using hashset though.

public class stringDuplicates {
    public static void removeDuplicates(String str, int idx, StringBuilder newStr, boolean[] map){
        if(idx == str.length()){
            System.out.println(newStr);
            return;
        }

        char currChar = str.charAt(idx);
        if(map[currChar-'a'] == true){  // it is a duplicate
            removeDuplicates(str, idx+1, newStr, map);
        }
        else{
            map[currChar - 'a'] = true;
            removeDuplicates(str, idx+1, newStr.append(currChar), map);
        }
    }
    public static void main(String[] args) {
        // String str = "ttejssaxennaa";
        String str = "hhelllow";
        StringBuilder sb = new StringBuilder("");
        boolean[] map = new boolean[26];
        removeDuplicates(str, 0, sb, map);
    }
}


// Traverse the string character by character using recursion.

// Use a boolean array (map) to track which characters (a-z) have already appeared.

// If a character hasn't appeared before, append it to newStr.

// Recurse forward regardless — index increases by 1 each time