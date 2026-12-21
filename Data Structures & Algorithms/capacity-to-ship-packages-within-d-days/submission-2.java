class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int s=0;

        int max=0;

        for(int i : weights)
        {
            s+=i;

            max=Math.max(max,i);
        }

        int l=max;

        int h=s;

        while(l<=h)
        {
            int mid=(l+h)/2;

            if(help(weights,mid,days))
            {
                h=mid-1;
            }
            else
                l=mid+1;
        }
        return l;
    }
    boolean help(int[] w,int mid,int days)
    {
        int d=1;

        int tot=0;

        for(int i : w)
        {
            if(tot+i>mid)
            {
                d++;

                tot=i;
            }
            else
            tot+=i;
        }
        return d<=days;
    }
}