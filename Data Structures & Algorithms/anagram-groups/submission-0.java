class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();

        for (String str : strs){
            char [] schararray = str.toCharArray();
            Arrays.sort(schararray);
            String newstr = new String(schararray);
            map.putIfAbsent(newstr , new ArrayList<>());
            map.get(newstr).add(str);
        }
        List<List<String>> ans = new ArrayList<>();

        for (List <String> res : map.values()){
            ans.add(res);
        }
        return ans;
    
    }
}
