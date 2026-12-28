// Last updated: 12/28/2026, 8:16:48 PM
1class Solution {
2    public int arraySign(int[] nums) {
3        int prd=1;
4        for(int num : nums){
5            if(num==0){
6                return 0;
7            }else if(num<0){
8                prd=-prd;
9            }
10        }
11    return prd;
12    }
13}