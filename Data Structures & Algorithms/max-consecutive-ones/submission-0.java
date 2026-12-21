class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n=nums.length,count=0,maxc=0;
        for(int i=0;i<n;i++){
            if(nums[i]==1){
                count++;
                maxc=Math.max(maxc,count);
            }
            else{
                count=0;
            }
        }
        return maxc;
    }
}