class Pair
{
    int node;

    int time;

    Pair(int node,int time)
    {
        this.node=node;

        this.time=time;
    }
}
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<Pair>> adj=new ArrayList<>();

        for(int i=0;i<=n;i++)
        {
            adj.add(new ArrayList<>());
        }

        int[] ti=new int[n+1];

        Arrays.fill(ti,Integer.MAX_VALUE);

        ti[k]=0;

        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->a.time-b.time);

        pq.add(new Pair(k,0));

        for(int[] time : times)
        {
            int u=time[0];

            int v=time[1];

            int t1=time[2];

            adj.get(u).add(new Pair(v,t1));
        }

        while(!pq.isEmpty())
        {
            int vert=pq.peek().node;

            int dist=pq.peek().time;

            pq.poll();

            if(dist>ti[vert])
                continue;

            for(Pair it : adj.get(vert))
            {
                int adjnode=it.node;

                int timer=it.time;

                if(ti[adjnode]>dist+timer)
                {
                    ti[adjnode]=dist+timer;

                    pq.add(new Pair(adjnode,ti[adjnode]));
                }
            }    
        }
        int max=0;

        for(int i=1;i<=n;i++)
        {
            if(ti[i]==Integer.MAX_VALUE)
                return -1;

            max=Math.max(max,ti[i]);    
        }

        return max;
    }
}
