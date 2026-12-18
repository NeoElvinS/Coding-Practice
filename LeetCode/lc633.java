class Solution {
    public boolean judgeSquareSum(int c) {
        long l=0;
        long h=(long)Math.sqrt(c);
        while(l<=h){
            if(l*l+h*h==c){
                return true;
            }
            else if(l*l+h*h<c){
                l++;
            }
            else{
                h--;
            }
        }
        return false;
    }
}