class Solution {
    public List<List<Integer>> findMatrix(int[] nums) {
        List<List<Integer>> list=new ArrayList<>();
        int max=nums[0];
        for(int i=0;i<nums.length;i++){
            if(nums[i]>max){
                max=nums[i];
            }
        }
        int[] freq=new int[max];
        for(int i=0;i<nums.length;i++){
            freq[nums[i]-1]++;
        }
        int i=0;
        while(true){
            List<Integer> arr=new ArrayList<>();
            for(int j=0;j<freq.length;j++){
                if(freq[j]>=1){
                    arr.add(j+1);
                    freq[j]--;
                }
            }
            if(arr.isEmpty()){
                break;
            }
            list.add(arr);
        }
        return list;
        
    }
}