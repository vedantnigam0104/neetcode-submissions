class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        for(int i=0;i<words.length-1;i++)
        {
            String s1=words[i];

            String s2=words[i+1];

            int len=Math.min(s1.length(),s2.length());

            boolean f=false;

            for(int j=0;j<len;j++)
            {
                if(s1.charAt(j)!=s2.charAt(j))
                {
                    int ind1=order.indexOf(s1.charAt(j));

                    int ind2=order.indexOf(s2.charAt(j));

                    if(ind1>ind2)
                        return false;

                    f=true; 

                    break;   
                }
            }
            if(!f && s1.length()>s2.length())
                    return false;
        }
        return true;
    }
}