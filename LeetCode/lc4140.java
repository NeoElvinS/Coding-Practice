class lc4140 {
    public long countPairs(int[] nums, int d) {
        int n=nums.length;
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            int t=nums[i];
            int sum=0;
            while(t>0){
                int r=t%10;
                sum+=r;
                t=t/10;
                
            }
            arr[i]=sum;
        }
        int freq[] =new int[82];
        long count=0;
        for(int j=d;j<n;j++){
            freq[arr[j-d]]++;
            count+=freq[arr[j]];
        }
        return count;
        
    }
}