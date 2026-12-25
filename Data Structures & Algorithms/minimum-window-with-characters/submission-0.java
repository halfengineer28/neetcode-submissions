class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character, Integer> tmap = new HashMap<>();

        for (char ch : t.toCharArray()) {
            tmap.put(ch, tmap.getOrDefault(ch, 0) + 1);
        }

        int need = tmap.size();

        int left = 0;
        int right = 0;
        int have = 0;
        int reslen = Integer.MAX_VALUE;
        int[] res = new int[] {-1, -1};
        HashMap<Character, Integer> smap = new HashMap<>();

        while (right < s.length()) {
            smap.put(s.charAt(right), smap.getOrDefault(s.charAt(right), 0) + 1);
            if (tmap.containsKey(s.charAt(right))
                && smap.get(s.charAt(right)).equals(tmap.get(s.charAt(right)))) {
                have++;
            }

            while (have == need) {
                if (reslen > (right - left + 1)) {
                    reslen = right - left + 1;
                    res[0] = left;
                    res[1] = right;
                }
                smap.put(s.charAt(left), smap.get(s.charAt(left)) - 1);
                if (tmap.containsKey(s.charAt(left)) && smap.get(s.charAt(left))
                    < tmap.get(s.charAt(left))) {
                    have--;
                }
                left++;
            }
            right++;
        }
        return reslen == Integer.MAX_VALUE ? "" :s.substring(res[0], res[1]+1);
    }
}
