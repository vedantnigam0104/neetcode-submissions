class Solution {
    public int openLock(String[] deadends, String target) {
       Set<String> set=new HashSet<>();

       for(String d : deadends)
        set.add(d);

       if(set.contains("0000"))
        return -1;

       Queue<String> pq=new LinkedList<>();

       Set<String> vis=new HashSet<>();

       pq.add("0000");

       vis.add("0000");

       int cnt=0;

       while(!pq.isEmpty())
       {
            int size=pq.size();

            while(size-- > 0)
            {
                String curr=pq.poll();

                if(curr.equals(target))
                    return cnt;

                for(int i=0;i<4;i++)
                {
                    int digit=curr.charAt(i)-'0';

                    int next=(digit+1)%10;

                    String s1=curr.substring(0,i)+next+curr.substring(i+1);

                    if(!set.contains(s1) && !vis.contains(s1))
                    {
                        vis.add(s1);

                        pq.offer(s1);
                    }

                    next=(digit-1+10)%10;

                    String s2=curr.substring(0,i)+next+curr.substring(i+1);

                    if(!set.contains(s2) && !vis.contains(s2))
                    {
                        vis.add(s2);

                        pq.offer(s2);
                    }
                }    
            }
            cnt++;
       }   
       return -1;
    }
}