class Solution {
    public int maxArea(int[] height) {
        int i=0;
        int j=height.length-1;
        int max=(j-i)*Math.min(j,i);
        while(i<j){
            if(height[i]<=height[j]){
                int compare=(j-i)*Math.min(height[i],height[j]);
                if(compare>max){
                    max=compare;
                }
                i++;
            }
            else{
                int compare=(j-i)*Math.min(height[i],height[j]);
                if(compare>max){
                    max=compare;
                }
                j--;
            }
        }
        return max;
    }
}