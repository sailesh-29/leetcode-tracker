// Last updated: 12/30/2026, 3:12:08 PM
1class Solution {
2    public List<Integer> findDisappearedNumbers(int[] nums) {
3        Arrays.sort(nums);
4        Set<Integer> set = new HashSet<>();
5        List<Integer> var = new ArrayList<>();
6        for(int i:nums){
7            set.add(i);
8        }
9        for(int i=1;i<=nums.length;i++){
10            if(!set.contains(i)){
11                var.add(i);
12            }
13        }
14        return var;
15    }
16}