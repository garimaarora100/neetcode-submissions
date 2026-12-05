class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> idxByVal =  new HashMap<>();
        for(int i=0;i<nums.length; i++){
            idxByVal.put(nums[i],i);
        }
        for(int i=0; i<nums.length;i++){
            int needed = target-nums[i];
            if(idxByVal.containsKey(needed) && idxByVal.get(needed)!=i){
                return new int[] {i, idxByVal.get(needed)};
            }
        }
        return new int[] {};
    }
}
