class Solution {
    public int numOfStrings(String[] patterns, String word) {
        int countOfSubstring = 0;
        for(String pattern : patterns){
            if(word.contains(pattern)){
                countOfSubstring++;
            }
        }
        return countOfSubstring;
    }
}