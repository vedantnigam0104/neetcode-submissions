class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj=new ArrayList<>();

        int[] indegree=new int[numCourses];

        for(int i=0;i<numCourses;i++)
        {
            adj.add(new ArrayList<>());
        }

        for(int[] pre : prerequisites)
        {
            int u=pre[0];

            int v=pre[1];

            adj.get(v).add(u);

            indegree[u]++;
        }

        Queue<Integer> pq=new LinkedList<>();

        for(int i=0;i<numCourses;i++)
        {
            if(indegree[i]==0)
                pq.offer(i);
        }

        List<Integer> li=new ArrayList<>();

        while(!pq.isEmpty())
        {
            int node=pq.poll();

            li.add(node);

            for(int adjn : adj.get(node))
            {
                indegree[adjn]--;

                if(indegree[adjn]==0)
                    pq.offer(adjn);
            }
        }
        if(li.size()!=numCourses)
            return new int[]{};

        int[] ans=new int[li.size()];

        for(int i=0;i<li.size();i++)
            ans[i]=li.get(i);

        return ans;        
    }
}
