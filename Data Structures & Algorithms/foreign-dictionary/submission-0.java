

public class Solution {
    public String foreignDictionary(String[] words) {
        Map<Character, Set<Character>> adj = new HashMap<>();
        Map<Character, Integer> indegree = new HashMap<>();

        // Every letter is a node
        for (String word : words) {
            for (char c : word.toCharArray()) {
                adj.putIfAbsent(c, new HashSet<>());
                indegree.putIfAbsent(c, 0);
            }
        }

        // The first differing letter of adjacent words gives an edge
        for (int i = 0; i < words.length - 1; i++) {
            String a = words[i], b = words[i + 1];
            int len = Math.min(a.length(), b.length());
            int j = 0;
            while (j < len && a.charAt(j) == b.charAt(j)) {
                j++;
            }

            if (j == len) {
                // A longer word cannot come before its own prefix
                if (a.length() > b.length()) {
                    return "";
                }
                continue;
            }

            if (adj.get(a.charAt(j)).add(b.charAt(j))) {
                char c = b.charAt(j);
                indegree.put(c, indegree.get(c) + 1);
            }
        }

        // Topological sort (Kahn's algorithm)
        Queue<Character> q = new ArrayDeque<>();
        for (char c : indegree.keySet()) {
            if (indegree.get(c) == 0) {
                q.offer(c);
            }
        }

        StringBuilder order = new StringBuilder();
        while (!q.isEmpty()) {
            char c = q.poll();
            order.append(c);
            for (char nei : adj.get(c)) {
                indegree.put(nei, indegree.get(nei) - 1);
                if (indegree.get(nei) == 0) {
                    q.offer(nei);
                }
            }
        }

        // Missing letters mean there is a cycle
        return order.length() == indegree.size() ? order.toString() : "";
    }
}