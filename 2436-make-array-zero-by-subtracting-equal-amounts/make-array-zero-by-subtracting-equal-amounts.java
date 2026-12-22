class Solution {
    public int minimumOperations(int[] nums) {
        int n = nums.length;
        int count = 0;
        Set<Integer> set = new HashSet<>();
           for(int i=0; i<n; i++){
              set.add(nums[i]);
           }
           for(int num: set){
                if(num>0){
                    count++;
                }
           }
           return count;
    }
}