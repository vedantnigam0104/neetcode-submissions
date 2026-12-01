class Solution {
    public String convertToTitle(int co) {
        String ans = "";

        while(co > 0) {
            co--;

            int rem = co % 26;

            char ch = (char)('A' + rem);

            ans = ch + ans;

            co /= 26;
        }

        return ans;
    }
}