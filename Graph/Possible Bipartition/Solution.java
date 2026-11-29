// 886. Possible Bipartition
class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        Queue<Integer> queue = new ArrayDeque<>();

        int[] visited = new int[n+1];

        for(int i=0;i<=n;i++){
            graph.add(new ArrayList<>());
        }

        for(int[] edge : dislikes){
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        for(int i=1;i<=n;i++){

            if(visited[i] != 0){
                continue;
            }

            queue.offer(i);
            visited[i] = 1;

            while(!queue.isEmpty()){

                int node = queue.poll();

                for(int neighbour : graph.get(node)){

                    if(visited[neighbour] == 0){
                        visited[neighbour] = -visited[node];
                        queue.offer(neighbour);
                    }
                    else if(visited[neighbour] == visited[node]){
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
