//Brute Force Approach
class Solution {
    public boolean rotateString(String s, String goal) {
        String st = s;
        for(int i=0;i<=s.length();i++)
        {
            if(st.equals(goal)) return true;
            st = s.substring(i) + s.substring(0,i);
        }
        return false;
    }
}

//Optimized Approach
class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length() != goal.length()) return false;
        String st = s + s;
        return st.contains(goal);
    }
}
