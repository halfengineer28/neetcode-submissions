class Solution {
    public String foreignDictionary(String[] words) {
        Map<Character, Set<Character>> adj = new HashMap<>();
        Map<Character, Integer> indegree = new HashMap<>();
        StringBuilder order = new StringBuilder();

        for (String word : words){
            for (char ch : word.toCharArray()){
                adj.putIfAbsent(ch, new HashSet<>());
                indegree.putIfAbsent(ch, 0);
            }
        }

        for (int i = 0; i < words.length-1; i++){
            String a = words[i];
            String b = words[i+1];
            int len = Math.min(a.length(), b.length());
            int j = 0;

            while(j < len && a.charAt(j) == b.charAt(j)){
                j++;
            }
            if (j == len){
                if (a.length() > b.length()){
                    return "";
                }
                continue;
            }

            if (adj.get(a.charAt(j)).add(b.charAt(j))){
                indegree.put(b.charAt(j), indegree.get(b.charAt(j)) + 1);    
            }
        }
            Queue<Character> que = new LinkedList<>();

            for (char ch : indegree.keySet()){
                if (indegree.get(ch) == 0){
                    que.add(ch);
                }
            }
        
            
            while (!que.isEmpty()){
                char ch = que.poll();
                order.append(ch);
                for (char neigh : adj.get(ch)){
                    indegree.put(neigh, indegree.get(neigh)-1);
                    if (indegree.get(neigh) == 0){
                        que.add(neigh);
                    }
                }
            }
        
      return order.length() == indegree.size() ? order.toString() : "";
    }
}
