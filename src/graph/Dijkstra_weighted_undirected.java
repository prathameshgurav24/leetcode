package graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Dijkstra_weighted_undirected {
    public static void main(String[] args) {
        int n=6;
        List<List<int[]>> adj= new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        int[][] edges={{0,1,4},{0,2,1},{2,1,2},{1,3,5},{2,3,8},{3,4,3},{2,5,10},{4,5,2}};

        for (int[] e : edges) {
            adj.get(e[0]).add(new int[]{e[1], e[2]});
            adj.get(e[1]).add(new int[]{e[0], e[2]});
        }
        
        for (List<int[]> is : adj) {
            for (int[] is2 : is) {
                System.out.print(Arrays.toString(is2)+"  ");
            }
            System.out.println();
        }

        int[] dist= new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[0]=0;
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[1]-b[1]);
        pq.add(new int[]{0,0});
        while (!pq.isEmpty()) {
            int[] cur=pq.poll();
            int node=cur[0];
            int d=cur[1];
            if (d>dist[node]) continue;
            for (int[] edge : adj.get(node)) {
                int next=edge[0];
                int nd=d+edge[1];
                if (nd<dist[next]) {
                    dist[next]=nd;
                    pq.add(new int[]{next,nd});
                }
            }
        }
        System.out.println("Shortest distance from source :"+Arrays.toString(dist));
    }
}
