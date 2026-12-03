class Solution {
    public int openLock(String[] deadends, String target) {

        Set<String> dead = new HashSet<>();

        for(String s : deadends) {
            dead.add(s);
        }

        if(dead.contains("0000"))
            return -1;

        Queue<String> q = new LinkedList<>();
        Set<String> vis = new HashSet<>();

        q.offer("0000");
        vis.add("0000");

        int cnt = 0;

        while(!q.isEmpty()) {

            int size = q.size();

            while(size-- > 0) {

                String curr = q.poll();

                if(curr.equals(target))
                    return cnt;

                for(int i = 0; i < 4; i++) {

                    int digit = curr.charAt(i) - '0';

                    // +1
                    int next = (digit + 1) % 10;

                    String s1 = curr.substring(0, i)
                            + next
                            + curr.substring(i + 1);

                    if(!dead.contains(s1) && !vis.contains(s1)) {
                        vis.add(s1);
                        q.offer(s1);
                    }

                    // -1
                    next = (digit - 1 + 10) % 10;

                    String s2 = curr.substring(0, i)
                            + next
                            + curr.substring(i + 1);

                    if(!dead.contains(s2) && !vis.contains(s2)) {
                        vis.add(s2);
                        q.offer(s2);
                    }
                }
            }

            cnt++;
        }

        return -1;
    }
}