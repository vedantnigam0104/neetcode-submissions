class Solution {
    public int numIslands(char[][] grid) {
       int m=grid.length;

       int n=grid[0].length;

       int cnt=0;

       boolean[][] vis=new boolean[m][n];

       for(int i=0;i<m;i++)
       {
            for(int j=0;j<n;j++)
            {
                if(!vis[i][j] && grid[i][j]=='1')
                {
                    cnt++;

                    dfs(i,j,grid,vis);
                }
            }
       } 
       return cnt;
    }
    void dfs(int r,int c,char[][] grid,boolean[][] vis)
    {
        vis[r][c]=true;

        int[] dr={1,0,-1,0};

        int[] dc={0,1,0,-1};

        for(int i=0;i<4;i++)
        {
            int nr=dr[i]+r;

            int nc=dc[i]+c;

            if(nr>=0 && nr<grid.length && nc>=0 && nc<grid[0].length && grid[nr][nc]=='1' && !vis[nr][nc])
                dfs(nr,nc,grid,vis);
        }
    }
}
