class Solution {
    public int maxProduct(int[] nums) {
        int maxPro = nums[0];
        int minPro = nums[0];
        int result = nums[0];
        for(int i=1; i<nums.length;i++){
            int currPro=nums[i];
            if(currPro<0){
                int temp=maxPro;
                maxPro=minPro;
                minPro=temp;
            }
            maxPro=Math.max(currPro, maxPro*currPro);
            minPro=Math.min(currPro,minPro*currPro);
            result=Math.max(result,maxPro);
        }
        return result;
    }
}
