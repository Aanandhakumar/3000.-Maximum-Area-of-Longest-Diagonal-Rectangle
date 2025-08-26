//3000. Maximum Area of Longest Diagonal Rectangle in java...


class Solution {
    public int areaOfMaxDiagonal(int[][] dimensions) {
        int n = dimensions.length;
        double maxDia = -1;
        
        int area = 0;
        for (int i = 0; i < n; i++) {
            int l = dimensions[i][0];
            int b = dimensions[i][1];
            double diag =  Math.sqrt((double)l * l + (double)b * b);
            if (maxDia < diag) {
                maxDia = diag;
                area = l*b;
            }else if(maxDia==diag){
                area = Math.max(area,l*b);
            }
        }
        return area;
    }
}
//tc O(n)
//sc O(1)
