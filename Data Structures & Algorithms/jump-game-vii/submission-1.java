class Solution {
    public boolean canReach(String s, int minJump, int maxJump) {
        int n=s.length();

        int far=0;

        Queue<Integer> pq=new LinkedList<>();

        pq.offer(0);

        while(!pq.isEmpty())
        {
            int ind=pq.poll();

            int st=Math.max(ind+minJump,far+1);

            for(int j=st;j<Math.min(ind+maxJump+1,n);j++)
            {
                if(s.charAt(j)=='0')
                {
                    pq.add(j);
                    if(j==n-1)
                        return true;
                }
            }
            far=ind+maxJump;
        }
        return false;
    }
}