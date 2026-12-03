class Solution {
    public int findJudge(int n, int[][] trust) {
        Map<Integer,Integer> map=new HashMap<>();

        Set<Integer> set=new HashSet<>();

        for(int[] t : trust)
        {
            int u=t[0];

            int v=t[1];

            set.add(u);

            map.put(v,map.getOrDefault(v,0)+1);
        }

        for(int key : map.keySet())
        {
            if(map.get(key)==n-1 && !set.contains(key))
                return key;
        }

        return -1;
    }
}