class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        
        int[][] g = obstacleGrid ;

        int m = g.length ; //rows
        int n = g[0].length ; //cols

        int[][] f = new int[m][n] ;

        for(int i=0; i<m; i++) {
            if(g[i][0] == 1 ) {
                f[i][0] = 0 ;
                break ;
            }
            else {
                f[i][0] = 1 ;
            }  
        }


        for(int j=0; j<n; j++) {
            if(g[0][j] == 1) {
                f[0][j] = 0 ;
                break ;
            }
            else {
                f[0][j] = 1 ;
            }
        }

        for(int i=1; i<m; i++) {
            for(int j=1; j<n; j++) {

                int left = g[i][j-1] ;
                int up = g[i-1][j] ;

                if(g[i][j] == 1) {
                    f[i][j] = 0 ;
                }

                if(left == 1 && up == 1){
                    f[i][j] = 0 ;
                }
                else if (left == 1 && up == 0) {
                    f[i][j] = f[i-1][j] ;
                }
                else if (left == 0 && up == 1){
                    f[i][j] = f[i][j-1] ;
                }
                else {
                    f[i][j] = f[i-1][j] + f[i][j-1] ;
                }

            }
        }
        // if bottom right is blocked 

        return ( g[m-1][n-1] == 1 ) ? 0 : f[m-1][n-1] ;
    }
}