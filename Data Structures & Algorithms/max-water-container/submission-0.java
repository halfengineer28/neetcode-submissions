class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length-1;
        int maxarea = 0;

        while (left < right){

           
            if (heights[left] <= heights[right]){
                int area = heights[left] * (right-left);
                maxarea = Math.max(maxarea, area);
                left++;
            }else{
                int area = heights[right] * (right-left);
                maxarea = Math.max(maxarea, area);
                right--;
            }

           

        }
        return maxarea;
    }
}
