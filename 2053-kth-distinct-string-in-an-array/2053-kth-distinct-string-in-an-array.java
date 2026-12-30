class Solution {
    public String kthDistinct(String[] arr, int k) {

        // int[] freq = new int[26];

        // for (String s : arr) {
        //     freq[s.charAt(0) - 'a']++;
        // }

        // for (String s : arr) {
        //     if (freq[s.charAt(0) - 'a'] == 1) {
        //         k--;
        //         if (k == 0) {
        //             return s;
        //         }
        //     }
        // }

        // return "";







        HashMap<String, Integer> freq = new HashMap<>();

        for (String s : arr) {
            freq.put(s, freq.getOrDefault(s, 0) + 1);
        }

        for (String s : arr) {
            if (freq.get(s) == 1) {
                k--;

                if (k == 0) {
                    return s;
                }
            }
        }

        return "";
        
    }
}