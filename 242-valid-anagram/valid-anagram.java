class Solution {
    public boolean isAnagram(String s, String t) {
        char[] ch=s.toCharArray();
        char[] hc=t.toCharArray();
        Arrays.sort(ch);
        Arrays.sort(hc);
        if(Arrays.equals(ch,hc)){
            return true ;
        }
        return false;
    }
}