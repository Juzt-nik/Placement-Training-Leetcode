// 75. Sort Colors - Counting Sort Algorithm

class Solution {
    public void sortColors(int[] nums) {
        int idx=0,c0=0,c1=0,c2=0;
        for(int num : nums){
            if(num==0) c0++;
            else if(num==1) c1++;
            else c2++;
        }
        idx=0;
        while(c0>0) { nums[idx++]=0;c0--; }
        while(c1>0) { nums[idx++]=1;c1--; }
        while(c2>0) { nums[idx++]=2;c2--; }
    }
}

// 75. Sort Colors - Dutch National Flag Algorithm

class Solution {
    public void swap(int nums[],int s,int e){
        int temp = nums[s];
        nums[s]=nums[e];
        nums[e]=temp;
    }
    public void sortColors(int[] nums) {
        int l=0,mid=0,h=nums.length-1;
        while(mid<=h){
            if(nums[mid]==0){
                swap(nums,l,mid);
                l++;
                mid++;
            }
            else if(nums[mid]==1) mid++;
            else{
                swap(nums,mid,h);
                h--;
            }
        }
    }
}


/* 
//Brute Force
class Solution {
    public void sortColors(int[] nums) {
        Arrays.sort(nums);
    }
}
or bubble sort
class Solution {
    public void sortColors(int[] nums) {
        for(int i=0;i<nums.length-1;i++){
            for(int j=0;j<nums.length-i-1;j++){
                if(nums[j]>nums[j+1]){
                    int temp = nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                }
            }
        }
    }
}
*/