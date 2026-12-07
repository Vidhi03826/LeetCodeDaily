
import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Stack<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        // 1. Build directed graph
        for (int[] pair : pairs) {

            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new Stack<>()).push(v);

            // Out-degree +1, In-degree -1
            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // 2. Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // 3. Iterative DFS (Hierholzer's Algorithm)
        Stack<Integer> st = new Stack<>();
        List<Integer> path = new ArrayList<>();

        st.push(start);

        while (!st.isEmpty()) {

            int node = st.peek();

            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {

                int next = graph.get(node).pop();
                st.push(next);

            } else {

                path.add(st.pop());
            }
        }

        // 4. Reverse the path
        Collections.reverse(path);

        // 5. Convert nodes into pairs
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}