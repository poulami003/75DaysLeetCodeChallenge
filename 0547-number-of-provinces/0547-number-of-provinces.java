class Solution {
    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> adjLs= new ArrayList<>();

        int v=isConnected.length;

        for(int i=0 ;i<=v ;i++){
            adjLs.add(new ArrayList<Integer>());
        }

        for(int i=1 ; i<=v ;i++){

            for(int j=1 ; j<=v ; j++){

                if(isConnected[i-1][j-1]==1 && i!=j){
                    adjLs.get(i).add(j);
                    adjLs.get(j).add(i);
                }
            }
        }

        int[] visited=new int[v+1];
        int count=0;

        for(int i=1 ; i<=v ;i++){

            if(visited[i] != 1){
                count++;
                dfs(i, visited , adjLs);
            }
        }

        return count;

    }

    public void dfs(int node , int[] visited ,ArrayList<ArrayList<Integer>> adjLs){

        visited[node]=1;

        for(int it : adjLs.get(node)){

            if( visited[it] != 1){
                dfs(it , visited , adjLs);
            }
        }
    }
}