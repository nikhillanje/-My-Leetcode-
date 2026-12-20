class Solution {
    public int[] nextGreaterElements(int[] arr) {

        int n = arr.length;
        int ans[] = new int[n];

        Stack<Integer> st = new Stack<>();

        // Insert all elements except last
        for(int i = n-2; i >= 0; i--) {
            st.push(arr[i]);
        }

        // Traverse from right to left
        for(int i = n-1; i >= 0; i--) {

            while(!st.isEmpty() && st.peek() <= arr[i]) {
                st.pop();
            }

            if(st.isEmpty()) {
                ans[i] = -1;
            }
            else {
                ans[i] = st.peek();
            }

            st.push(arr[i]);
        }

        return ans;



        // int n = arr.length;
        // int ans[] = new int[n];

        // Stack<Integer> st = new Stack<>();

        // for (int i = 2 * n - 1; i >= 0; i--) {

        //     int idx = i % n;

        //     while (!st.isEmpty() && st.peek() <= arr[idx]) {
        //         st.pop();
        //     }

        //     if (i < n) {
        //         if (st.isEmpty()) {
        //             ans[idx] = -1;
        //         }
        //         else {
        //             ans[idx] = st.peek();
        //         }
        //     }

        //     st.push(arr[idx]);
        // }

        // return ans;
    }
}