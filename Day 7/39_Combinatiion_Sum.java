class Solution {
    public void sum(int[] candidates, int target, int index, List<Integer>sublist, List<List<Integer>> ans){
        if(target<0) return;
        if(target==0){
            ans.add(new ArrayList<>(sublist));
            return;a
        }
        for(int i=index;i<candidates.length;i++){
            sublist.add(candidates[i]);
            sum(candidates, target-candidates[i], i, sublist, ans);
            sublist.remove(sublist.size()-1);
        }
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> sublist = new ArrayList<>();
        sum(candidates, target, 0, sublist, ans);
        return ans;
    }
}