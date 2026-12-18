class Solution {
    public int trap(int[] height) {

        int[] h = height ;

        int n = h.length;

        int[] l_m = new int[n] ;
        int[] r_m = new int[n] ;

        l_m[0] = 0;
        r_m[n-1] = 0;

        for(int i=1; i<n; i++) {
            l_m[i] = (l_m[i-1] > h[i-1]) ? l_m[i-1] : h[i-1] ;
        } 

        for(int i=n-2; i>=0; i--) {
            r_m[i] = (r_m[i+1] > h[i+1]) ? r_m[i+1] : h[i+1] ;
        }

        int amount = 0;

        for(int i=1; i<n-1; i++) {
            int w_i = Math.min(l_m[i], r_m[i]) - h[i] ;
            if(w_i > 0) {
                amount += w_i ;
            }
        }

        return amount ;
        
    }
}


