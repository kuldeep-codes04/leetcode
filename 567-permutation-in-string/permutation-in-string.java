class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] map1=new int[26];
        
        for(int i=0; i<s1.length(); i++){
            map1[s1.charAt(i)-'a']++;
        }
        for(int i=0; i<s2.length()-s1.length()+1; i++){
            int [] map2=new int[26];
            int k=i;
            while(k<(i+s1.length())){
                map2[s2.charAt(k)-'a']++;
                k++;

            }
            if(Arrays.equals(map1,map2)){
                return true;
            }

        }
        return false;
    }
}