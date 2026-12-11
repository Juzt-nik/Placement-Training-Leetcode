//Brute Force Approach
class Solution {
    public boolean isSubsequence(String s, String t) {
        if(s.length()==0) return true;
        if(t.length()==0) return false;
        int index=-1;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            int found = t.indexOf(ch, index + 1); 
            if (found == -1) return false;
            index = found;
        }
        return true;
    }
}

//Optimized Approach
class Solution {
    public boolean isSubsequence(String s, String t) {

        if(s.length()==0) return true;
        if(t.length()==0) return false;

        int i=0;
        for(int k=0;k<t.length() && i<s.length();k++)
            if(s.charAt(i)==t.charAt(k)) i++;

         return i==s.length();
    }
}