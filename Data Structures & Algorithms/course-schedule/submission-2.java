class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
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

            adj.get(u).add(v);

            indegree[v]++;
        } 

        Queue<Integer> pq=new LinkedList<>();

        List<Integer> li=new ArrayList<>();

        for(int i=0;i<numCourses;i++)
        {
            if(indegree[i]==0)
            {
                pq.offer(i);
            }
        }

        while(!pq.isEmpty())
        {
            int node=pq.poll();

            li.add(node);

            for(int adjn : adj.get(node))
            {
                indegree[adjn]--;

                if(indegree[adjn]==0)
                {
                    pq.offer(adjn);
                }
            }
        }
        return li.size()==numCourses?true:false;
    }
}
