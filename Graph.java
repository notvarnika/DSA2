import java.util.ArrayList;
import java.util.List;

public class Graph {
    //pair class
    class Par{
        int node;
        int weight ;
        Par(int n, int w){
            node =n;
            weight=w;
        }
        @Override
        public String toString(){
            return "("+node+","+weight+")";
        }
    }
    //end
    //adjmatrix
    int  adjMatrix[][];
    //pair list
    List<List<Par>>adjWithW;
    //adjlist
    List<List<Integer>> adjList;

    //constructor for graph use tto initialise adj list, adj matrix, adj pair list(w weiht)
        Graph(int nodes){
            adjMatrix= new  int[nodes][nodes];//4x4[0..]
            adjList = new ArrayList<>();
            for(int i =0;i<nodes;i++){
                adjList.add(new ArrayList<>());
            }
            //adj list w weight
            adjWithW= new ArrayList<>();
            for(int i =0;i<nodes;i++){
                adjWithW.add(new ArrayList<>());
            }
        }
//normal entry for adj list
    void addEdgeUsingList(int edges[][], boolean isDirected){
        for(int edge[]:edges){
            int u = edge[0];
            int v= edge[1];
            //directed
            if(isDirected) {
                adjList.get(u).add(v);
            }
            //undirected
            else {
                adjList.get(u).add(v);
                adjList.get(v).add(u);
            }
        }
    }

    //0->[1,2]
    //1->[0,2]
    //printing normal list
    void printList(){
            for(int i=0;i<adjList.size();i++){
                System.out.print(i+"->");
                System.out.print("[");
                for(int j=0;j<adjList.get(i).size();j++){
                    System.out.print(adjList.get(i).get(j)+",");
                }
                System.out.print("]");
                System.out.println();
            }
    }

//idk what this is
    void addEdgeUsingListW(int edges[][], boolean isDirected){
        for(int edge[]:edges){
            int u = edge[0];
            int v= edge[1];
            int w = edge[2];
            //directed
            if(isDirected) {
                Par pair = new Par(v,w);
                adjWithW.get(u).add(pair);
            }
            //undirected
            else {
                Par pair1 = new Par(v,w);
                Par pair2= new Par(u,w);
                adjWithW.get(u).add(pair1);
                adjWithW.get(v).add(pair2);
            }
        }
    }

    void printListW(){
        for(int i=0;i<adjWithW.size();i++){
            System.out.print(i+"->");
            System.out.print("[");
            for(int j=0;j<adjWithW.get(i).size();j++){
                System.out.print(adjWithW.get(i).get(j)+",");
            }
            System.out.print("]");
            System.out.println();
        }
    }
        //normal adding od edge in adj matrix no weifht
        void addEdge(int edges[][], boolean isDirected){
            for(int edge[]:edges){
                int u = edge[0];
                int v= edge[1];
                //directed
                if(isDirected) {adjMatrix[u][v]=1;}
                //undirected
                else {
                    adjMatrix[u][v] = 1;
                    adjMatrix[v][u] = 1;
                }
            }
        }
        //add edge for adj matrix w weight
    void addEdgeW(int edges[][], boolean isDirected){
        for(int edge[]:edges){
            int u = edge[0];
            int v= edge[1];
            int w = edge[2];
            //directed
            if(isDirected) {adjMatrix[u][v]=w;}
            //undirected
            else {
                adjMatrix[u][v] = w;
                adjMatrix[v][u] = w;
            }
        }
    }
    //print matrix
        void print(){
            for(int i=0;i< adjMatrix.length;i++){
                for(int j =0;j< adjMatrix.length;j++){
                    System.out.print(adjMatrix[i][j]+",");
                }
                System.out.println();
            }
        }
        void degreeUNDI(int [][]edges, int nodes){
            int degree[] = new int[nodes];
            for(int edge[]:edges){
                int u = edge[0];
                int v = edge[1];
                degree[u]++;degree[v]++;
            }
            for (int i =0;i<nodes;i++){
                System.out.println(i+"->"+degree[i]);
            }
        }

    void degreeDI(int [][]edges, int nodes){
        int[] indegree = new int[nodes];
        int [] outdegree = new int[nodes];
        for(int edge[]: edges){
            int from = edge[0];
            int to = edge[1];
            indegree[to]++;
            outdegree[from]++;
        }
        for (int i =0;i<nodes;i++){
            System.out.println(i+"->"+indegree[i]+outdegree[i]);
        }
    }


    static void main() {
       /* int edges[][] ={{0,1},{0,2},{1,3}};
        int nodes =4;
        Graph g = new Graph(nodes);
        g.addEdge(edges, false);
        g.print();

        System.out.println();
        Graph g1 = new Graph(nodes);
        g1.addEdge(edges, true);
        g1.print();

        int edges[][] ={{0,1,20},{0,2,10},{1,3,30}};
        int nodes =4;
        Graph g = new Graph(nodes);
        g.addEdgeW(edges, false);
        g.print();

        int edges[][] ={{0,1},{0,2},{1,3}};
        int nodes =4;
        Graph g = new Graph(nodes);
        g.addEdgeUsingList(edges, false);
        g.printList();

        System.out.println();
        Graph g1 = new Graph(nodes);
        g1.addEdgeUsingList(edges, true);
        g1.printList();

        int edges[][] ={{0,1,20},{0,2,10},{1,3,30}};
        int nodes =4;
       Graph g = new Graph(nodes);
        g.addEdgeUsingListW(edges, false);
        g.printListW();
        System.out.println();
        Graph g1 = new Graph(nodes);
        g1.addEdgeUsingListW(edges, true);
        g1.printListW();

*/
        int nodes =4;
        int edges[][] ={{0,1,20},{0,2,10},{1,3,30}};
        Graph g = new Graph(nodes);
        g.degreeUNDI(edges, nodes);
        g.degreeDI(edges, nodes);
    // DEGREE OF nodes
        //edges
        //directed graph
        //{0,2}      0--2
        //{0,1}      |
        //{1,3}      1--3



    }

}
