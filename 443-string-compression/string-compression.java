class Solution {
    public int compress(char[] chars) {
        int k=0;
        int n=chars.length;
        for(int i=0; i<n; i++){
            char ch=chars[i];
            int count=0;
            while(i<n && chars[i]==ch){
                count ++;
                i++;
            }
            if(count>1){
                chars[k]=ch;
                k++;
               String str= Integer.toString(count);
                for(int m=0; m<str.length(); m++){
                    chars[k]=str.charAt(m);
                    k++;
                }

            }else if(count==1){
                chars[k]=ch;
                k++;
            }
            i--;
        }
        chars = Arrays.copyOf(chars, k);
        return k;
        
    }
}