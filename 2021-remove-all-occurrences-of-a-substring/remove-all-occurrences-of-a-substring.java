class Solution {
    public String removeOccurrences(String s, String part) {
        StringBuilder sb=new StringBuilder(s);
        int i=0;
        int j=part.length();
        while(sb.indexOf(part)!=-1){
            boolean is=sb.substring(i,j).contains(part);
            if(is==true){
                sb.delete(i,j);
                i=0;j=part.length();
            }else{i++;j++;}
        }
        return sb.toString();
    }
}