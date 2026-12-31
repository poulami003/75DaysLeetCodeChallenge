class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        
        ArrayList<ArrayList<Integer>> adj= new ArrayList<>();
        ArrayList<Integer> result= new ArrayList<>();
        int n= graph.length;


        for(int i=0 ;i<n ;i++){
            adj.add(new ArrayList<>());
        }
        int[] indegree= new int[n];

        //reverse all edges
        //so that we need the node that dont have outdegree node so that doing reverve we count outdegree as indegree
        for(int i=0 ;i<n ;i++){
            for(int j : graph[i]){

                adj.get(j).add(i);
                indegree[i]++;
            }
        }
        // then apply topological sort
        Queue<Integer> q= new LinkedList<>();

        for(int i=0 ;i<n ; i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }

        while( !q.isEmpty()){

            int node = q.peek();
            q.poll();
            result.add(node);

            for(int it: adj.get(node)){

                indegree[it]--;
                if(indegree[it]==0){
                    q.add(it);
                }
            }
        }

        //but atlast we have to sort them
        Collections.sort(result);
        return result;
    }
}