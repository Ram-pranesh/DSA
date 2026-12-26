class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq = new int[101];
        for(int i=0; i<bulbs.size(); i++){
            freq[ bulbs.get(i) ]++;
        }
        List<Integer> res = new ArrayList<>();
        for(int i=0; i<=100; i++){
            if(freq[i]%2!=0)    res.add(i);
        }
        return res;
    }
}