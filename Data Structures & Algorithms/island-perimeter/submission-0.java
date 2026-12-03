class Solution {
    public int islandPerimeter(int[][] grid) {
        int m=grid.length;

        int n=grid[0].length;

        boolean[][] vis=new boolean[m][n];

        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(grid[i][j]==1 && !vis[i][j])
                {
                    return help(i,j,grid,vis);
                }
            }
        }
        return 0;
    }
    int help(int r,int c,int[][] grid,boolean[][] vis)
    {
        vis[r][c]=true;

        int ans=0;

        int[] dr={1,0,-1,0};

        int[] dc={0,1,0,-1};

        for(int i=0;i<4;i++)
        {
            int nr=dr[i]+r;

            int nc=dc[i]+c;

            if(nr<0 || nc<0 || nr>=grid.length || nc>=grid[0].length || grid[nr][nc]==0)
                ans++;

            if(nr>=0 && nr<grid.length && nc>=0 && nc<grid[0].length && !vis[nr][nc] && grid[nr][nc]==1)
            {
                ans+=help(nr,nc,grid,vis);
            }
        }
        return ans;
    }
}