class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int oldValue = operations[i][0];
            int newValue = operations[i][1];
            int val =  map.remove(oldValue);
            nums[val] = newValue;
            map.put(newValue,val);
        }
        return nums;
    }
}