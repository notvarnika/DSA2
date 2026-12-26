import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Graphop1 {
     int [][]adj ;
   boolean[]visited;
    Graphop1(int nodes){
       adj= new int[nodes][nodes];
       visited= new boolean[nodes];
    }
    void addEdge(int[][]edges){
for (int [] e :edges){
    int u = e[0];
    int v = e[1];
    adj[u][v]=1;
    adj[v][u]=1;
}}
 void dfs(int start){
Arrays.fill(visited, false);
dfsdo(start);
}
 void dfsdo(int node){
visited[node]=true;
    System.out.println(node+" ");
for(int i =0;i<adj.length;i++){
    if(adj[node][i]==1&&!visited[i]){
        dfsdo(i);
    }
}
}

void bfs(int strt){
        Arrays.fill(visited,false);
    Queue<Integer>q = new LinkedList<>();

        visited[strt]=true;
        q.add(strt);
        while (!q.isEmpty()){
            int node = q.poll();
            System.out.print(node+"");
            for(int i=0;i<adj.length;i++){
                if(adj[node][i]==1&&!visited[i]){
                    visited[i]=true;
                    q.add(i);
                }
            }
        }

}

    static void main(String[] args) {
        Graphop1 g = new Graphop1(5);
        int[][] edges = {
                {0, 1}, {0, 2}, {1, 3}, {2, 4}
        };
        g.addEdge(edges);
        g.bfs(0);
    }
}
