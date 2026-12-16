class Solution {
    public void subs(int[] nums, Set<List<Integer>> ans, int idx, List<Integer> sublist){
        ans.add(new ArrayList<>(sublist));
        for (int i = idx; i < nums.length; i++) {
            sublist.add(nums[i]);
            subs(nums, ans, i + 1, sublist);
            sublist.remove(sublist.size() - 1);
        }
        
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> ans = new HashSet<>();
        List<Integer> sublist = new ArrayList<>();
        subs(nums, ans, 0, sublist);
        List<List<Integer>> result = new ArrayList<>(ans);
        return result;
    }
}