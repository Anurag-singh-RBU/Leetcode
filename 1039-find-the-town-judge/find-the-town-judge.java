class Solution {
    public int findJudge(int n, int[][] trust) {

        int len = trust.length;

        if(n == 1) return 1;

        int[] inDeg = new int[n + 1];
        int[] outDeg = new int[n + 1];

        for(int i = 0 ; i < len ; i++){

            int a = trust[i][0];
            int b = trust[i][1];

            inDeg[b]++;
            outDeg[a]++;

        }

        for(int i = 0 ; i <= n ; i++){

            if(inDeg[i] == n - 1){

                if(outDeg[i] == 0){

                    return i;

                }
            }
        }

        return -1;
        
    }
}