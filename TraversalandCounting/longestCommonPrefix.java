class Solution {
    public String longestCommonPrefix(String[] strs) {
        // step -1 Sort the array of the string 
        Arrays.sort(strs);
        // setp -2 Now compare first string and the last string 
        String str1 = strs[0]; // first 
        String str2 = strs[strs.length-1] ;  // last 
        // Now compare and increase the index 
        int index = 0 ;
        while (index < str1.length()){
            if(str1.charAt(index) == str2.charAt(index)){ // if same , go forward
               index++;
            }else{ // if not same then stop
               break;
            }
        }

        // now find the solution
        return index > 0 ? str1.substring(0,index) : "";
    }
}

// Time Complexity : O(n)

// Space Complexity : O(1)

