class Solution {
    public int evalRPN(String[] arr) {

        Stack <Integer> st = new Stack<>();
        
        for(int i = 0 ; i < arr.length ; i++){
            
            String ele = arr[i];
            
            if(!ele.equals("+") && !ele.equals("-") &&
               !ele.equals("*") && !ele.equals("/") &&
               !ele.equals("^")){
                
                int n = Integer.parseInt(ele);
                
                st.push(n);
            }
            else{
                
                int n2 = st.pop();
                int n1 = st.pop();
                
                if(ele.equals("+")){
                    st.push(n1+n2);
                }
                else if(ele.equals("-")){
                    st.push(n1-n2);
                }
                else if(ele.equals("*")){
                    st.push(n1*n2);
                }
                else if(ele.equals("/")){
                    st.push(n1/n2);
                }
            }
            
            
        }
        
        return st.peek();
        
    }
}