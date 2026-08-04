class Solution {
    public List<Integer> findMissingElements(int[] nums) {
       Arrays.sort(nums);
        int len = nums.length; 
        int cntr = nums[0] + 1;
        List<Integer> resultList = new ArrayList<Integer>();
       for(int i = 0; i < len-1; i++){
        while(cntr != nums[i+1]){
            resultList.add(cntr);
            cntr++;
        }
        cntr = nums[i + 1] + 1;
       }   
        return resultList;
    }
}