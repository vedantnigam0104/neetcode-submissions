class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res=new ArrayList<>();

        List<Integer> li=new ArrayList<>();

        help(1,n,k,li,res);

        return res;
    }
    void help(int st,int n,int k,List<Integer> li,List<List<Integer>> res)
    {
        if(li.size()==k)
        {
            res.add(new ArrayList<>(li));

            return;
        }

        for(int i=st;i<=n;i++)
        {
            li.add(i);

            help(i+1,n,k,li,res);

            li.remove(li.size()-1);
        }
    }
}