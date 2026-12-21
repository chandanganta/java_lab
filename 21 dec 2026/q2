class Solution {
    public String reverse(String s) {
        String ans = "";
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            st.push(ch);
        }
        while (!st.empty()) {
            ans = ans + st.pop();
        }
        return ans;
    }
}
