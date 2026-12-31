class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        List<List<String>> arL = new ArrayList<>();
        HashMap<String, ArrayList<String>> map = new HashMap<>();

        for(int i = 0 ; i < strs.length; i++){

            char[] ch = strs[i].toCharArray();
            Arrays.sort(ch);
            String str = new String(ch);

            if(!map.containsKey(str)){
                map.put(str, new ArrayList<>());
            }

            map.get(str).add(strs[i]);

        }

        for(String key : map.keySet()) {

            arL.add(map.get(key));

        }

        return arL;
        
    }
}