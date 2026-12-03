class Solution {
    public int minimumEffortPath(int[][] heights) {
        int m=heights.length;

        int n=heights[0].length;

        int[][] dist=new int[m][n];

        for(int[] d : dist)
            Arrays.fill(d,Integer.MAX_VALUE);

        dist[0][0]=0;

        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[2]-b[2]);

        pq.add(new int[]{0,0,0});

        while(!pq.isEmpty())
        {
            int[] curr=pq.poll();

            int r=curr[0];

            int c=curr[1];

            int effort=curr[2];

            if(effort>dist[r][c])
                continue;

            if(r==m-1 && c==n-1)
                return effort;

            int[] dr={1,0,-1,0};

            int[] dc={0,1,0,-1};

            for(int i=0;i<4;i++)
            {
                int nr=dr[i]+r;

                int nc=dc[i]+c;

                if(nr>=0 && nr<m && nc>=0 && nc<n)
                {
                    int neweffort=Math.max(effort,Math.abs(heights[nr][nc]-heights[r][c]));
                    if(neweffort<dist[nr][nc])
                    {
                        dist[nr][nc]=neweffort;
                        pq.offer(new int[]{nr,nc,neweffort});
                    }
                }
            }    
        }
        return -1;   
    }
}