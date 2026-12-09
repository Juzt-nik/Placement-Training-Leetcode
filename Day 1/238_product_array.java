class Solution {
    public int[] productExceptSelf(int[] nums) {
        int ans[] = new int[nums.length];
        Arrays.fill(ans,1);
        int l=1,r=1;
        for (int i=0;i<nums.length;i++){
            ans[i] *= l; l *= nums[i];
        } 
        for(int i=nums.length -1; i>=0; i--){
            ans[i] *= r; r *= nums[i];
        }
        return ans;
    }
}
/* 
//Brute Force
class Solution {    
    public int[] productExceptSelf(int[] nums) {
        int ans[] = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            int prod=1;
            for(int j=0;j<nums.length;j++){
                if(i!=j){
                    prod *= nums[j];
                }
            }
            ans[i]=prod;
        }
        return ans;
    }
}
*/