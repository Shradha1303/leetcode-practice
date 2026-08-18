class Solution {
    public int largestInteger(int[] nums, int k) {
        int n = nums.length;
        if(k == n)
            return Arrays.stream(nums).max().getAsInt();
        if(k == 1){
            HashMap<Integer, Integer> freq = new HashMap<>();
            for(int num: nums){
                freq.put(num, freq.getOrDefault(num, 0) + 1);
            }
           int ans = -1;
           for(int num: nums){
            if(freq.get(num) == 1){
                ans = Math.max(ans, num);
            }
           }
           return ans;
        }
        int foundFirst = 0;
        int foundLast = 0;
        for(int i = 0; i < n; i++){
            if(nums[i] == nums[0]){
                foundFirst++;
            }
            if(nums[i] == nums[n - 1]){
                foundLast++;
            }
        }
       return  Math.max(foundFirst > 1 ? -1: nums[0] ,foundLast > 1 ? -1: nums[n - 1]);
    }
}