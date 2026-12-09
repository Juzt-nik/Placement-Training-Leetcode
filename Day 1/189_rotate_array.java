class Solution {
    public void rev(int nums[],int s,int e){
        while(s<e){
            int temp = nums[s];
            nums[s]=nums[e];
            nums[e]=temp;

            s++;
            e--;
        }
    }
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k%n;
        rev(nums,0,n-1);
        rev(nums,0,k-1);
        rev(nums,k,n-1);
    }
}
/*
//Brute Force
class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k%n;
        for(int i=0;i<k;i++){
            int last = nums[n-1];
            for(int j=n-1;j>0;j--){
                nums[j]=nums[j-1];
            }
            nums[0]=last;
        }
    }
}
*/