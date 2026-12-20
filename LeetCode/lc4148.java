class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] count=new int[26];
        char[] warr=word.toCharArray();
        for(char w:warr){
            count[w-'a']++;
        }
        int sum=0;
        for(int i=0;i<chars.length();i++){
            int tot=limits[i];
            while(count[chars.charAt(i)-'a']!=0 && tot>0){
                count[chars.charAt(i)-'a']--;
                tot--;
                sum++;
            }
        }
        return sum;
    }
}