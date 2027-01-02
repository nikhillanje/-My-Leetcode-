class Solution {
    public int secondHighest(String s) {

        TreeSet<Integer> tree = new TreeSet<>();

        int secMax = -1;

        for(int i = 0 ; i < s.length(); i++){
            char ch = s.charAt(i);

            if(ch == '0' || ch == '1' || ch == '2' || ch == '3' || ch == '4' || ch == '5' || ch == '6' || ch == '7' || ch == '8' || ch == '9'){

                int num = ch - '0';

                tree.add(num);

            }

        }

        if (tree.size() >= 2) {
            tree.pollLast();
            secMax = tree.last();
        }

        return secMax;
        
    }
}