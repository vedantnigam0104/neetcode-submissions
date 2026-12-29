class Solution {
    public int findJudge(int n, int[][] trust) {
       Set<Integer> set=new HashSet<>();

       if(n==1)
        return 1;

       Map<Integer,Integer> map=new HashMap<>();

       for(int[] t : trust)
       {
            int a=t[0];

            int b=t[1];

            set.add(a);

            map.put(b,map.getOrDefault(b,0)+1);
       } 
       for(int key : map.keySet())
       {
            if(map.get(key)==n-1 && !set.contains(key))
                return key;
       }
       return -1;
    }
}