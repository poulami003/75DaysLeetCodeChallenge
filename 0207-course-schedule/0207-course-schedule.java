class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> ls= new ArrayList<>();

        for(int i=0 ; i<numCourses ; i++){
            ls.add(new ArrayList<>());
        }

        for(int[] it : prerequisites){
        
            ls.get(it[1]).add(it[0]);
        }

        int[] indegree= new int[numCourses];

        for(int i=0 ; i<numCourses ; i++){

            for(int it : ls.get(i)){
                indegree[it]++;
            }
        }

        Queue<Integer> q= new LinkedList<>();
        ArrayList<Integer> topo_sort= new ArrayList<>();
        for(int i=0 ; i<numCourses ; i++){

            if(indegree[i]==0){
                q.add(i);
            }
        }

        while(!q.isEmpty()){

            int node=q.peek();
            q.poll();
            topo_sort.add(node);

            for(int it : ls.get(node)){
                indegree[it]--;
                if(indegree[it]==0){
                    q.add(it);
                }
            }

        }

        if(topo_sort.size()==numCourses){
            return true;
        }

        return false;
    }
}