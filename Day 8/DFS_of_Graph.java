//DFS Trversal of Graph
import java.util.*;
class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int v = sc.nextInt();
        int e = sc.nextInt();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<v;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<e;i++){
            int u = sc.nextInt();
            int v1 = sc.nextInt();
            adj.get(u).add(v1);
            adj.get(v1).add(u);
        }
        boolean vis[] = new boolean[v];
        for(int i=0;i<v;i++){
            if(!vis[i]){
                dfs(i,adj,vis);
            }
        }
    }
    public static void dfs(int node,ArrayList<ArrayList<Integer>> adj,boolean vis[]){
        vis[node] = true;
        System.out.print(node+" ");
        for(Integer it:adj.get(node)){
            if(!vis[it]){
                dfs(it,adj,vis);
            }
        }
    }
}