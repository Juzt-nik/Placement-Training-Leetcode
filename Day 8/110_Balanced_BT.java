class Solution{ 
 public boolean isBalanced(TreeNode root) {
        return balanced(root) != -1;
    }
    public int balanced(TreeNode root){
        if(root == null) return 0;
        int lt = balanced(root.left);
        int rt = balanced(root.right);
        if(lt == -1 || rt == -1) return -1;
        if(Math.abs(lt-rt)>1) return -1;
        return 1+Math.max(lt,rt);
    }
}