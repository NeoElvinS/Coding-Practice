class Solution {
    public int nthMagicalNumber(int n, int a, int b) {
        long mod=(long)(Math.pow(10,9)+7);
        long A=a;
        long B=b;
        while(B!=0){
            long temp=B;
            B=A%B;
            A=temp;
        }
        long gcd=A;
        long lcm=(a*b)/gcd;
        long l=(long)Math.min(a,b);
        long r=(long)n*Math.min(a,b);
        while(l<=r){
            long mid=(l+r)/2;
            if((mid/a)+(mid/b)-(mid/lcm)<n){
                l=mid+1;
            }
            else{
                r=mid-1;
            }
        }
        return (int)(l%mod);
        
    }
}