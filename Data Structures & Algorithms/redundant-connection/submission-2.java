class Solution {
    int[] par;

    int[] rank;
    public int[] findRedundantConnection(int[][] edges) {
        int n=edges.length;

        par=new int[n+1];

        rank=new int[n+1];

        for(int i=0;i<=n;i++)
        {
            par[i]=i;

            rank[i]=1;
        }

        for(int[] edge : edges)
        {
            int u=edge[0];

            int v=edge[1];

            if(!union(u,v))
            {
                return new int[]{u,v};
            }
        }

        return new int[]{0};
    }
    int findpar(int[] par,int x)
    {
        if(par[x]!=x)
        {
            par[x]=findpar(par,par[x]);
        }

        return par[x];
    }

    boolean union(int u,int v)
    {
        int pu=findpar(par,u);

        int pv=findpar(par,v);

        if(pu==pv)
            return false;
        else
        {
            if(rank[pu]>rank[pv])
            {
                par[pv]=pu;
            }
            else if(rank[pv]>rank[pu])
            {
                par[pu]=pv;
            }
            else
            {
                par[pv]=pu;

                rank[pu]++;
            }
        }
        return true;    
    }
}
