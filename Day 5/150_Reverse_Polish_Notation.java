class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for(String s : tokens){
            if(s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")){
            int n1 = st.pop();
            int n2 = st.pop();
            if(s.equals("+")) st.push(n1+n2);
            else if(s.equals("-")) st.push(n2-n1);
            else if(s.equals("*")) st.push(n1*n2);
            else st.push(n2/n1);
        }
        else st.push(Integer.valueOf(s));
        }
        return st.pop();
    }
}