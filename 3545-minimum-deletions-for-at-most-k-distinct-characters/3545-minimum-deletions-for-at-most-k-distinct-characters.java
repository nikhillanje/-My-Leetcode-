class Solution {
    public int minDeletion(String s, int k) {

        HashMap<Character,Integer> map = new HashMap<>();

        int ans = 0;

        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);

            if(map.containsKey(ch)){
                map.put(ch , map.get(ch)+1);
            }
            else{
                map.put(ch , 1);
            }
        }

        int mapSize = map.size();

        if(mapSize <= k){
            return 0;
        }
        else{

            
            while(map.size() > k){

                // 1. Find the key with the smallest value
                char minKey = '\0';
                int temp = Integer.MAX_VALUE;
               for (Map.Entry<Character, Integer> entry : map.entrySet()) {
                  if (entry.getValue() < temp) {
                    temp = entry.getValue();
                    minKey = entry.getKey();
                   }
                }

                // 2. Remove that pair from the HashMap (if map wasn't empty)
                if (!map.isEmpty()) {
                  map.remove(minKey);
                }

                ans = ans + temp;

            }

        }

        return ans;
        
    }
}