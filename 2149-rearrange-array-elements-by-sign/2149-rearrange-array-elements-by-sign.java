class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] ans=new int[nums.length];
        int e=1;
        int p=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>=0){
                ans[p]=nums[i];
                p+=2;
            }
            else{
                ans[e]=nums[i];
                e+=2;
            }
        }
        return ans;
    }
}