class Solution {
    public String reverseWords(String s) {
        StringBuilder a=new StringBuilder();

        
        int i=s.length()-1;
        int j=i;
        while(i>=0){
            if(s.charAt(i)==' '){
                while(i>=0 && s.charAt(i)==' '){
                i--;j--;
            }}
            if(i<0){
                break;
            }
            while(i>0 && s.charAt(i-1)!=' '){
                i--;

            }
            a.append(s,i,j+1);
            a.append(' ');
            i--;
            j=i;

        }
         return a.toString().trim();

    }
}