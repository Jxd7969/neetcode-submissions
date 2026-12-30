class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        String[][] strs2 = new String[strs.length][2];
        for(int i= 0 ; i<strs.length;i++)
        
        {
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            strs2[i][0]=new String(chars);
            strs2[i][1] = strs[i];
        }
        Arrays.sort(strs2,Comparator.comparing(row->row[0]));
        
        List<List<String>> ans = new ArrayList<>();
        int j =0;
        while(j<strs.length)
        {
            List<String> sub = new ArrayList<>() ;
            sub.add(strs2[j][1]);
            
            int k = j + 1;
    while (k < strs.length && strs2[j][0].equals(strs2[k][0])) {
        sub.add(strs2[k][1]);
        k++;
    }
    ans.add(sub);
    j = k;
            
        }
        return ans;
    }
}
