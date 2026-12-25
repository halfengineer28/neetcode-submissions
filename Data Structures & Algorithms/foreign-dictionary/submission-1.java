class Solution {
    public String foreignDictionary(String[] words) {
        Map<Character, Set<Character>> adj = new HashMap<>();
        Map<Character, Integer> indegree = new HashMap<>();


        for (String word : words){
            for (char ch : word.toCharArray()){
                adj.putIfAbsent(ch, new HashSet<>());
                indegree.putIfAbsent(ch, 0);
            }
        }

        for (int i = 0; i < words.length-1; i++){
            String a = words[i];
            String b = words[i + 1];
            int len = Math.min(a.length(), b.length());
            int left = 0;
            
            while (left < len && a.charAt(left) == b.charAt(left)){
                left++;
            }

            if (left == len){
                if (a.length() > b.length()){
                    return "";
                }
                continue;
            }

            if (adj.get(a.charAt(left)).add(b.charAt(left))){
                char c = b.charAt(left);
                indegree.put(c, indegree.get(c) + 1);
            }
        }

        Queue <Character> queue = new LinkedList<>();
        for (char key : indegree.keySet()){
            if (indegree.get(key) == 0){
                queue.add(key);
            }
        }
        StringBuilder order = new StringBuilder();
        while(!queue.isEmpty()){
            char ch = queue.poll();
            order.append(ch);
            for (char c : adj.get(ch)){
                indegree.put(c, indegree.get(c) - 1);
                if (indegree.get(c) == 0){
                    queue.add(c);
                }
            }
        }
      return order.length() == indegree.size() ?  order.toString() : "" ;
    }
}
