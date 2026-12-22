class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        int n=s.length();
        int uni=0;
        for(int i=0;i<n;i++){
            freq[s.charAt(i)-'a']++;
        }
        for(int i=0;i<26;i++){
            if(freq[i]>=1){
                uni++;
            }
        }
        int[] arr=new int[uni];
        int idx=0;
        for(int i=0;i<26;i++){
            if(freq[i]>=1){
                arr[idx++]=freq[i];

            }
        }
        Arrays.sort(arr);
        int count=0;
        for(int i=0;i<uni-k;i++){
            count+=arr[i];
        }
        return count;
    }
}