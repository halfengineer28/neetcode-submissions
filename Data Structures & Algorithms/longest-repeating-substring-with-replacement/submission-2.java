class Solution {
    public int characterReplacement(String s, int k) {

        Set<Character> set = new HashSet<>();
        for (char ch : s.toCharArray()){
            set.add(ch);
        }
        int maxlen = 0;
        for (char ch : set){
            int left = 0;
            int maxf = 0;
            for (int right = 0; right < s.length(); right++){
                if (ch == s.charAt(right)){
                    maxf++;
                }

                while ((right - left + 1) - maxf > k){
                    if(s.charAt(left) == ch){
                        maxf--;
                    }
                    left++;
                }
                maxlen = Math.max(maxlen, (right-left+1));
            }
        }
        return maxlen;
        
    }
}
