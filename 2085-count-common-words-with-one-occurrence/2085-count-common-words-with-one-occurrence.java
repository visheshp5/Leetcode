class Solution {
    public int countWords(String[] words1, String[] words2) {
        HashMap<String,Integer> map=new HashMap<>();
        for(int i=0;i<words1.length;i++){
            map.put(words1[i],map.getOrDefault(words1[i],0)+1);
        }
        int ans=0;
        HashMap<String,Integer> map1=new HashMap<>();
        for(int i=0;i<words2.length;i++){
            map1.put(words2[i],map1.getOrDefault(words2[i],0)+1);
        }
        for(int i=0;i<words2.length;i++){
            if(map1.get(words2[i])==1&&map.get(words2[i])!=null&&map.get(words2[i])==1)ans++;
        }
        return ans;
    }
}