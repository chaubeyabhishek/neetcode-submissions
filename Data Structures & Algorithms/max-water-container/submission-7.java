class Solution {
    public int maxArea(int[] heights) {
        int l = 0;
        int r = heights.length-1;
        int ans = 0;
        while(l < r){
            int w = r-l;
            int le = Math.min(heights[l],heights[r]);
            int area = w * le;
            ans = Math.max(ans , area);
            if(heights[l] < heights[r]){
                l++;
            }
            else{
                r--;
            }
        }

        return ans;
    }
}
