class Solution {
    public int maxProduct(int[] nums) {
        int maxPro = nums[0];
        int currPro = 1;
        for(int i=0; i<nums.length;i++){
            currPro*=nums[i];
            maxPro = Math.max(currPro, maxPro);
            // if(currPro<0) currPro=1;
        }
        return maxPro;
    }
}
