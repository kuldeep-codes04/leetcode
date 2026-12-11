class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] map1=new int[26];
        if(s1.length()>s2.length()){
            return false;
        }
        
        for(int i=0; i<s1.length(); i++){
            map1[s1.charAt(i)-'a']++;
        }
        int [] map2=new int[26];
        for(int i=0; i<s1.length(); i++){
            map2[s2.charAt(i)-'a']++;
        }
    
            int j=0;
            int k=s1.length();
            while(k<(s2.length())){
                if(Arrays.equals(map1,map2)){
                    return true;
                }else{
                    map2[s2.charAt(k)-'a']++;
                    map2[s2.charAt(j)-'a']--;
                    k++;j++;
                }
                

            }
        

        
        return Arrays.equals(map1,map2);
    }
}