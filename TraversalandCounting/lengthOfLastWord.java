class Solution {
    public int lengthOfLastWord(String s) {
        int length = 0 ;
        // We are looking for the last word , so let's go from backward
        for (int i = s.length()-1 ; i >= 0 ; i--){
            if(s.charAt(i) != ' '){
                // that means we found a letter of the word
                length++;
            } else { // means it is a white space or " "
               // case - 1 : Till Now no word is there so leave 
               // case - 2 : it is the start of the last word
               if(length > 0) return length;                    
            }
        }
        return length;
    }
}

// Time Complexity : O(n)


// Space Complexity : O(1)
