class Solution {
    public int smallestNumber(int n, int t) {
        
        for (int i = 0; i < 10; i++) {
            int product = 1;
            int tempNumber = n + i;
            while (tempNumber > 0) {
                product *= tempNumber % 10;
                tempNumber = tempNumber / 10;
            }
            if(product % t == 0)
                return n + i;
        }
        return -1;
    }
}