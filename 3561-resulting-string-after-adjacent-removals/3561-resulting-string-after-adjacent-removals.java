class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (st.length() > 0) {
                char last = st.charAt(st.length() - 1);
                if ((Math.abs(c - last) == 1) || (c == 'a' && last == 'z') || (c == 'z' && last == 'a')) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }
            st.append(c);
        }
        return st.toString();
    }
}