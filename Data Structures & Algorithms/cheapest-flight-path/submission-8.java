class Pair
{
    int node;

    int price;

    Pair(int node,int price)
    {
        this.node=node;

        this.price=price;
    }
}

class Tuple
{
    int source;

    int costing;

    int stops;

    Tuple(int source,int costing,int stops)
    {
        this.source=source;

        this.costing=costing;

        this.stops=stops;
    }
}
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        Queue<Tuple> pq=new LinkedList<>();

        int[] p=new int[n];

        Arrays.fill(p,Integer.MAX_VALUE);

        pq.add(new Tuple(src,0,0));

        p[src]=0;

        List<List<Pair>> adj=new ArrayList<>();

        for(int i=0;i<n;i++)
        {
            adj.add(new ArrayList<>());
        }

        for(int[] f : flights)
        {
            int u=f[0];

            int v=f[1];

            int p1=f[2];

            adj.get(u).add(new Pair(v,p1));
        }

        while(!pq.isEmpty())
        {
            int node=pq.peek().source;

            int cost=pq.peek().costing;

            int stops=pq.peek().stops;

            pq.poll();

            if(stops>k)
                continue;

            for(Pair it : adj.get(node))
            {
                int adjnode=it.node;

                int pricing=it.price;

                if(p[adjnode]>cost+pricing && stops<=k)
                {
                    p[adjnode]=cost+pricing;

                    pq.add(new Tuple(adjnode,p[adjnode],stops+1));
                }
            }    
        }
        return p[dst]==Integer.MAX_VALUE?-1:p[dst];
    }
}
