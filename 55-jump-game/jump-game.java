class Solution {
    public boolean canJump(int[] nums) {

        int[] a = nums ;
        int n = a.length; 

        boolean[] f = new boolean[n] ;
        f[0] = true ;
        
        for(int i=1; i<n; i++) {
            for(int j=i-1; j>=0; j--) {
                if( f[j] && a[j]>= (i-j) ){
                    f[i] = true ;
                    break ;
                }
            }
        }
        return f[n-1] ;
    }
}

