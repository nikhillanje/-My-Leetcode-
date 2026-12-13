class Solution {
    public String replaceDigits(String s) {

        StringBuilder sb = new StringBuilder();

        for(int i = 0 ; i < s.length() ; i++){

            char ch = s.charAt(i);

            if(ch >= 'a' && ch <= 'z'){
                sb.append(ch);
            }
            else{

                int n = ch - '0';

                char prev = s.charAt(i-1);
                int prevPos = prev - 'a' + 1;

                int add = n +  prevPos;
                char nextChar = (char) ('a' + add - 1);

                sb.append(nextChar);

            }
            
        }

        return sb.toString();
        
    }
}