class Solution {
    public int orangesRotting(int[][] grid) {
       int m=grid.length;

       int n=grid[0].length;

       int fresh=0;

       int time=0;

       Queue<int[]> pq=new LinkedList<>();

        int[] dr={1,0,-1,0};

        int[] dc={0,1,0,-1};

       for(int i=0;i<m;i++)
       {
            for(int j=0;j<n;j++)
            {
                if(grid[i][j]==1)
                    fresh++;

                else if(grid[i][j]==2)
                    pq.add(new int[]{i,j}); 

                else
                    continue;       
            }
       }
       while(!pq.isEmpty())
       {
            int size=pq.size();

            boolean rot=false;

            for(int i=0;i<size;i++)
            {
                int[] curr=pq.poll();

                int r=curr[0];

                int c=curr[1];

                for(int j=0;j<4;j++)
                {
                    int nr=dr[j]+r;

                    int nc=dc[j]+c;

                    if(nr>=0 && nr<grid.length && nc>=0 && nc<grid[0].length && grid[nr][nc]==1)
                    {
                        fresh--;

                        grid[nr][nc]=2;

                        pq.add(new int[]{nr,nc});

                        rot=true;
                    }
                }
            }
            if(rot)
                time++;
       } 
       return fresh==0?time:-1;
    }
}
