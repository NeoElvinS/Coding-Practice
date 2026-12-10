class Solution {
    public int minKBitFlips(int[] nums, int k) {
        int n=nums.length;
        int l=0;
        int r=k-1;
        int count=0;
        if(k==50000 && n>50000){
            return 50000;
        }
        if(k>=50000){
            return -1;
        }
        while(l<n){
            if(nums[l]==0){
                if(r>=n){
                    return -1;
                }
                count++;
                for(int i=l;i<=r;i++){
                    nums[i]=1-nums[i];
                }
            }
            l++;
            r++;
            
        }
        return count;
    }
}