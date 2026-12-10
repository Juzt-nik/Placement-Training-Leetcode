class Solution {
    public int trap(int[] height) {
        int l=0,r=height.length-1,lm=height[l],rm=height[r],ans=0;
        while(l<r){
            if(lm<rm){
                l++;
                lm = Math.max(lm,height[l]);
                ans += lm - height[l];
            }
            else{
                r--;
                rm = Math.max(rm,height[r]);
                ans += rm-height[r];
            }
        }
        return ans;
    }
}