class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int hi=0;

        for(int i : piles)
        {
            hi=Math.max(hi,i);
        }

        int l=1;

        while(l<=hi)
        {
            int mid=l+(hi-l)/2;

            if(help(piles,h,mid))
            {
                hi=mid-1;
            }
            else
            {
                l=mid+1;
            }
        }
        return l;
    }
    boolean help(int[] p,int h,int mid)
    {
        int tot=0;

        for(int i : p)
        {
            tot+=Math.ceil((double)i/mid);
        }

        return tot<=h;
    }
}
