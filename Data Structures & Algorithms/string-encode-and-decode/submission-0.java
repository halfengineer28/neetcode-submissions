class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();

        for (String str : strs){
            sb.append(str.length()).append('#').append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> ans = new ArrayList<>();
        int i = 0;
        while (i < str.length()){
            int j = i;
            while (str.charAt(j) != '#'){
                j++;
            }
        
            String length = str.substring(i, j);
            int len = Integer.parseInt(length);
            int start = j+1;
            int end =  start + len;
            String newStr = str.substring(start, end);
            ans.add(newStr);
            i = end;



        }
        return ans;


    }
}
