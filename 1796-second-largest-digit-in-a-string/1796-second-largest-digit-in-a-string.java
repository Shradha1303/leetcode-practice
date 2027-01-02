class Solution {
    public int secondHighest(String s) {
        int largestDigit = -1;
        int secondLargestDigit = -1;

        for(int idx = 0; idx < s.length(); idx++){
            char ch = s.charAt(idx);

            if(Character.isDigit(ch)){
                int digit = ch - '0';
                if( digit > largestDigit){
                    secondLargestDigit = largestDigit;
                    largestDigit = digit;
                }else if( digit > secondLargestDigit && digit < largestDigit){
                    secondLargestDigit = digit;
                }
            }
        }
        return secondLargestDigit;
    }
}