class Solution {

    class Pair{

        int first;
        int second;
        int distance;

        public Pair(int f , int s , int d){
            this.first=f;
            this.second=s;
            this.distance=d;
        }
    }

    //tc=O(n*m)+O(n*m*4)
    //sc=O(n*m) + O(n*m)+O(n*m) , visited array , distance array , queue
    public int[][] updateMatrix(int[][] mat) {
        
        int n=mat.length;
        int m=mat[0].length;

        //we are using visited array because do not make changes in the original array 
        int[][] visited= new int[n][m];
        int[][] distance=new int[n][m];

        Queue<Pair> q= new LinkedList<>();

        //first collect all the 0's and put them into a queue and mar visited array
        for(int i=0 ;i<n; i++){

            for(int j=0 ;j<m ;j++){

                if( mat[i][j]==0){
                    q.add(new Pair(i ,j ,0));
                    visited[i][j]=0;
                }
                else{
                    visited[i][j]=1;
                }
            }
        }

        int[] delRow={0,-1,0,1};
        int[] delCol={-1, 0,1,0};
         while( !q.isEmpty()){

            int r=q.peek().first;
            int c=q.peek().second;
            int d=q.peek().distance;
            distance[r][c]=d;
            q.poll();

            //now check four neighbours and if anyone found 1 make it 0 , put it into the queue and calculate the ditance
            for(int i=0 ;i<4 ;i++){

                int nRow=r+delRow[i];
                int nCol=c+delCol[i];

                
                if(nRow>=0 && nRow<n && nCol>=0 && nCol<m && visited[nRow][nCol]==1){

                    visited[nRow][nCol]=0;
                    q.add(new Pair(nRow, nCol ,d+1));
                }
            }
            
        }
        return distance;
    }

}