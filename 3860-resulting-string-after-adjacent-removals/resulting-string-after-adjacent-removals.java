class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);

            if (sb.isEmpty()) {
                sb.append(curr);
            } else {
                char top = sb.charAt(sb.length() - 1);

                if ((top + 1 - 'a') % 26 == curr - 'a' ||
                    top - 'a' == (curr + 1 - 'a') % 26) {
                    sb.deleteCharAt(sb.length() - 1);
                } else {
                    sb.append(curr);
                }
            }
        }

        return sb.toString();
    }
}