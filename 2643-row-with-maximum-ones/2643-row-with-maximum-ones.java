class Solution {

    public int[] rowAndMaximumOnes(int[][] mat) {

        int count = 0;

        int indx = 0;

        for(int i = 0; i < mat.length; i++) {

            int ones = 0;

            for(int j = 0; j < mat[i].length; j++) {

                if(mat[i][j] == 1) {

                    ones+=mat[i][j];
                }
            }

            if(ones > count) {

                count = ones;

                indx = i;
            }
        }

        return new int[]{indx, count};
    }
}