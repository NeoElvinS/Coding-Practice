class Solution {
    public int poorPigs(int buckets, int minutesToDie, int minutesToTest) {
        int outcome=minutesToTest/minutesToDie+1;
        int p=0;
        while(Math.pow(outcome,p)<buckets){
            p++;
        }
        return p;
    }
}