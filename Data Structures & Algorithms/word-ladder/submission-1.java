class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList)
    {
       if(!wordList.contains(endWord) || beginWord.equals(endWord))
        return 0;

       Set<String> word=new HashSet<>(wordList);

       Queue<String> pq=new LinkedList<>();

       pq.offer(beginWord);

       int cnt=0;

       while(!pq.isEmpty())
       {
            cnt++;

            for(int i=pq.size();i>0;i--)
            {
                String str=pq.poll();

                if(str.equals(endWord))
                    return cnt;

                for(int j=0;j<str.length();j++)
                {
                    for(char ch='a';ch<='z';ch++)
                    {
                        if(ch==str.charAt(j))
                            continue;

                        String s1=str.substring(0,j) + ch + str.substring(j+1);

                        if(word.contains(s1))
                        {
                            pq.offer(s1);

                            word.remove(s1);
                        }
                    }
                }    
            }
       }
       return 0;  
    }
}
