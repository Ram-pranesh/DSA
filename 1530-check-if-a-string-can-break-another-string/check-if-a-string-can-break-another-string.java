class Solution {
    public boolean checkIfCanBreak(String s1, String s2) {
        char[] t1 = s1.toCharArray();
        char[] t2 = s2.toCharArray();
        Arrays.sort(t1);
        Arrays.sort(t2);
        boolean a = true;
        boolean b= true;
        for(int i=0; i<s1.length(); i++){
            if(t1[i] < t2[i]) a = false;
            if(t1[i] > t2[i]) b =  false;
        }
        return a||b;
    }
}