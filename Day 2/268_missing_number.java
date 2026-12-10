class Solution {
    public int missingNumber(int[] nums) {
        Arrays.sort(nums);int i;
        for(i=0;i<nums.length;i++)
            if(nums[i]!=i)
            break;
        return i;
    }
}

//Sum Approach
class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int sum = n*(n+1)/2;
        for(int i=0;i<n;i++){
            sum -= nums[i];
        }
        return sum;
    }
}   

/* 
//Brute Force Approach
class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        for(int i=0;i<n;i++){
            if(nums[i] != i){
                return i;
            }
        }
        return n;
    }
}
*/