class Pair
{
    int row;

    int col;

    int cost;

    Pair(int row,int col,int cost)
    {
        this.row=row;

        this.col=col;

        this.cost=cost;
    }
}
class Solution {
    public int minimumEffortPath(int[][] heights) {
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->a.cost-b.cost);

        int[][] dist=new int[heights.length][heights[0].length];

        for(int[] d : dist)
            Arrays.fill(d,Integer.MAX_VALUE);

        dist[0][0]=0;    

        pq.add(new Pair(0,0,0));

        while(!pq.isEmpty())
        {
            int r=pq.peek().row;

            int c=pq.peek().col;

            int cost=pq.peek().cost;

            pq.poll();

            if(cost>dist[r][c])
                continue;

            if(r==heights.length-1 && c==heights[0].length-1)
                return cost;

            int[] dr={1,0,-1,0};

            int[] dc={0,1,0,-1};

            for(int i=0;i<4;i++)
            {
                int nr=dr[i]+r;

                int nc=dc[i]+c;

                if(nr>=0 && nc>=0 && nr<heights.length && nc<heights[0].length)
                {
                    int neweffort=Math.max(cost,Math.abs(heights[nr][nc]-heights[r][c]));
                    if(neweffort<dist[nr][nc])
                    {
                        dist[nr][nc]=neweffort;
                        pq.add(new Pair(nr,nc,neweffort));
                    }
                }
            }
        }
        return -1;
    }
}