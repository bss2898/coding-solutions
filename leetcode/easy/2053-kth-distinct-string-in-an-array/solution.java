class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer> hm=new LinkedHashMap<>();
        int order=0;
        for(int i=0;i<arr.length;i++){
            String str=arr[i];
            //int count[]=hm.getOrDefault(str,new int[]{0,});
            hm.put(str,hm.getOrDefault(str,0)+1);
        }
        for(String str:hm.keySet()){

            if(hm.get(str)==1){
                order++;
            }
            if(hm.get(str)==1&&order==k){
                return str;
            }
            
        }
        return "";
    }
}