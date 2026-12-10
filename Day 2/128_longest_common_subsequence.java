class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet <Integer> map = new HashSet<>(); int lg=0;
        for(int num : nums) map.add(num);
        for(int num : map){
            if (!map.contains(num - 1)){
                int c = num;
                int len = 1;
                    while (map.contains(c+1)) {
                        c++;
                        len++;
                }
                lg = Math.max(lg,len);
            }
        }
        return lg;
    }
}