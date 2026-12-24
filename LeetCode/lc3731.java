class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int[] freq=new int[nums[n-1]];
        for(int i=0;i<n;i++){
            freq[nums[i]-1]++;
        }
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=nums[0];i<=nums[n-1];i++){
            if(freq[i-1]==0){
                list.add(i);
            }
        }
        return list;


        
    }
}