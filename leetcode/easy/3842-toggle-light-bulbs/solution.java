class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res=new ArrayList<>();
        boolean state[]=new boolean[100];
        for(int bulb:bulbs){
            state[bulb-1]=!(state[bulb-1]);
        }
        for(int i=0;i<100;i++){
            if(state[i]){
                res.add(i+1);
            }
        }
        return res;
    }
}