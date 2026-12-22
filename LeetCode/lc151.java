class Solution {
    public String reverseWords(String s) {
        String[] st=s.trim().split("\\s+");
        int n=st.length;
        StringBuilder sb=new StringBuilder();
        for(int i=n-1;i>=0;i--){
            sb.append(st[i]);
            if(i!=0){
                sb.append(" ");
            }
        }
        return sb.toString();
        
    }
}