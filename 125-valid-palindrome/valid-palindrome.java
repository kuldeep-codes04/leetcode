class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sc=new StringBuilder();
        for(int i=0;  i<s.length(); i++){
            int ch=s.charAt(i);
            if(ch>=65 && ch<=90){
                ch=ch+32;
                sc.append((char)ch);
            }else if(ch>=97 && ch<=122){
                
                sc.append((char)ch);
            }
            else if(ch<=57 && ch>=48){
                sc.append((char)ch);}
                else{continue;}

        }
        
        for(int i=0; i<sc.length()/2; i++){
            if(sc.charAt(i)!=sc.charAt(sc.length()-1-i)){
                return false;
            }
        }
        return true;

        
    }
}