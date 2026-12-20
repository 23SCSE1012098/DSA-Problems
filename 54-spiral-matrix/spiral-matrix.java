
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> list = new ArrayList<>();

        int startrow = 0;
        int endrow = matrix.length - 1;

        int startcol = 0;
        int endcol = matrix[0].length - 1;

        while (startrow <= endrow && startcol <= endcol) {

            // Left to Right
            for (int i = startcol; i <= endcol; i++) {
                list.add(matrix[startrow][i]);
            }
            startrow++;

            // Top to Bottom
            for (int j = startrow; j <= endrow; j++) {
                list.add(matrix[j][endcol]);
            }
            endcol--;

            // Right to Left
            if (startrow <= endrow) {
                for (int j = endcol; j >= startcol; j--) {
                    list.add(matrix[endrow][j]);
                }
                endrow--;
            }

            // Bottom to Top
            if (startcol <= endcol) {
                for (int i = endrow; i >= startrow; i--) {
                    list.add(matrix[i][startcol]);
                }
                startcol++;
            }
        }

        return list;
    }
}
