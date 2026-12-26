class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list=new ArrayList<>();
        int[] arr=new int[100];
        for(int bulb:bulbs){
            arr[bulb-1]++;
        }
        for(int i=0;i<100;i++){
            if(arr[i]%2==1){
                list.add(i+1);
            }
        }
        return list;
    }
}