class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        char[] st=s.toCharArray();
        for(int i=0;i<n;i++){
            if(i%2==1){
                st[i]=(char)(st[i-1]+(st[i]-'0'));
            }
        }
        return new String(st);

        
    }
}