class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Set<List<Integer>> res=new HashSet<>();

        List<Integer> li=new ArrayList<>();

        boolean[] pick=new boolean[nums.length];

        help(nums,li,res,pick);

        return new ArrayList<>(res);
    }
    void help(int[] nums,List<Integer> li,Set<List<Integer>> res,boolean[] pick)
    {
        if(li.size()==nums.length)
        {
            res.add(new ArrayList<>(li));

            return;
        }

        for(int i=0;i<nums.length;i++)
        {
            if(!pick[i])
            {
                li.add(nums[i]);

                pick[i]=true;

                help(nums,li,res,pick);

                li.remove(li.size()-1);

                pick[i]=false;
            }
        }
    }
}