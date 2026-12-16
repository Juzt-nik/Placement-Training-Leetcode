class Solution {
    public void subs(int[] nums, List<List<Integer>> ans, int idx, List<Integer> sublist){
        ans.add(new ArrayList<>(sublist));
        for (int i = idx; i < nums.length; i++) {
            sublist.add(nums[i]);
            subs(nums, ans, i + 1, sublist);
            sublist.remove(sublist.size() - 1);
        }
        
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> sublist = new ArrayList<>();
        subs(nums, ans, 0, sublist);
        return ans;
    }
}
