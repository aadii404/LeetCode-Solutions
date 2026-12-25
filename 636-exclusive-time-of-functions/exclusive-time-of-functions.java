class Solution {
    public int[] exclusiveTime(int n, List<String> logs) {
        int[] result = new int[n];
        Stack<Integer> st = new Stack<>();
        int prevTime = 0;

        for (String curr : logs) {
            String[] log = curr.split(":");

            int id = Integer.parseInt(log[0]);
            String state = log[1];
            int time = Integer.parseInt(log[2]);

            if (state.equals("start")) {
                if (!st.isEmpty()) {
                    result[st.peek()] += time - prevTime;
                }
                st.push(id);
                prevTime = time;
            } else {
                result[st.pop()] += time - prevTime + 1;
                prevTime = time + 1;

            }
        }

        return result;
    }
}