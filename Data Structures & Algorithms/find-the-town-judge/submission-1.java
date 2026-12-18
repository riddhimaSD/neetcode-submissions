// One Array Sol
class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] score = new int[n+1];

        for(int i = 0;i<trust.length;i++){
            score[trust[i][0]]--;
            score[trust[i][1]]++;
        }

        for(int i = 1;i<=n;i++){
            if(score[i]==n-1) return i;
        }

        return -1;

    }
}



// // Two Array Sol 
// class Solution {
//     public int findJudge(int n, int[][] trust) {
//         int[] in = new int[n+1];
//         int[] out = new int[n+1];

//         for(int i = 0;i<trust.length;i++){
//             out[trust[i][0]]++;
//             in[trust[i][1]]++;
//         }

//         for(int i = 1;i<=n;i++){
//             if(out[i]==0 && in[i]==n-1) return i;
//         }

//         return -1;
//     }
// }