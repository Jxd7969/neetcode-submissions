class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs,Comparator.comparingInt(String::length));
        String ans = "";
        int n = strs[0].length();
        int j = 0;
        while(j < n  )
        {
            char cur = strs[0].charAt(j);
            for(int i = 1; i<strs.length;i++)
            {
                if(cur != strs[i].charAt(j))
                {
                    return ans; 
                }

            }
            ans=ans+cur;
            j++;
        }
        return ans; 
    }
}