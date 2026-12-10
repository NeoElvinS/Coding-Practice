class Solution {
    public int minOperations(int[] nums) {
        int n=nums.length;
        int l=0;
        int r=2;
        int count=0;
        while(r<n){
            if(nums[l]==0){
                count+=1;
                nums[l]=1;
                if(nums[l+1]==0){
                    nums[l+1]=1;
                }
                else{
                    nums[l+1]=0;
                }
                if(nums[r]==0){
                    nums[r]=1;
                }
                else{
                    nums[r]=0;
                }
                
            }
            l++;
            r++;

        }
        if(nums[n-2]==1 && nums[n-1]==1){
            return count;
        }
        else{
            return -1;
        }
        
        
    }
}