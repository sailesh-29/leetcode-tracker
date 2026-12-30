// Last updated: 12/30/2026, 12:37:30 PM
1class Solution {
2    public List<List<Integer>> generate(int numRows) {
3        List<List<Integer>> triangle = new ArrayList<>();
4
5        for (int rowNum = 0; rowNum < numRows; rowNum++) {
6            List<Integer> row = new ArrayList<>();
7            List<Integer> prevRow = rowNum > 0 ? triangle.get(rowNum - 1) : null;
8
9            for (int j = 0; j <= rowNum; j++) {
10                if (j == 0 || j == rowNum) {
11                    row.add(1);
12                } else {
13                    row.add(prevRow.get(j - 1) + prevRow.get(j));
14                }
15            }
16
17            triangle.add(row);
18        }
19
20        return triangle;
21    }
22}