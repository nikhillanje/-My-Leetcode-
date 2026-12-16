class Solution {
    public int[] shortestToChar(String s, char c) {

        int []ans = new int [s.length()];

        ArrayList<Integer> idx = new ArrayList<>();

        for(int i = 0 ; i < s.length() ; i++){

            char ch = s.charAt(i);

            if(ch == c){
                idx.add(i);
            }
        }

        for(int i = 0 ; i < s.length(); i++){

            int minDiff = Integer.MAX_VALUE;

            for(int j = 0 ; j < idx.size() ; j++){

                int diff = Math.abs(i-idx.get(j));

                if(diff <= minDiff){
                    minDiff = diff;
                }
            }

            ans[i] = minDiff;
            
        }

        return ans;


    }
}