class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int m=matrix.length-1;
        int n=matrix[0].length-1;
        int strow=0;
        int endrow=m;
        int stcol=0;
        int endcol=n;
        //print uppercol
        while(strow<=endrow && stcol<=endcol){
        for(int i=stcol; i<=endcol; i++){
            result.add(matrix[strow][i]);
        }
        for(int j=strow+1; j<=endrow; j++){
            result.add(matrix[j][endcol]);
        }
        for(int i=endcol-1; i>=stcol; i--){
            if(strow==endrow){
                break;
            }
            result.add(matrix[endrow][i]);
        }
        for(int j=endrow-1; j>=strow+1; j--){
            if(stcol==endcol){
                break;
            }
            result.add(matrix[j][strow]);
        }
        strow++;
        endrow--;
        stcol++;
        endcol--;  
    }
    return result;
}}