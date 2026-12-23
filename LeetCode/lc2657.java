class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int n=A.length;
        int[] freq=new int[n];
        int[] res=new int[n];
        int count=0;
        for(int i=0;i<n;i++){
            freq[A[i]-1]++;
            freq[B[i]-1]++;
            if(freq[A[i]-1]==2){
                count++;
            }
            if(freq[B[i]-1]==2 && A[i]!=B[i]){
                count++;
            }
            res[i]=count;
        }
        return res;    
    }
}