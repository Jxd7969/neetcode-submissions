class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] ans = new int[2*n ];
        for(int i = 0; i < n ; i++)
        {
            ans[i]=nums[i];
        }
        int j = n ;int k =0;
        while(j<2*n)
        {
            ans[j]=nums[k];
            j++;k++;
        }
        return ans;     
    }
}