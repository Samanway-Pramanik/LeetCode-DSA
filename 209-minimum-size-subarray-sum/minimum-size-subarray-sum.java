class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int t = target ;
        int[] a = nums ;

        int n = a.length ;

        int L = 0;
        int min_len = Integer.MAX_VALUE  ;
        int sum = 0 ;

        for(int R=0; R<n; R++) {
            sum += a[R] ;

            if(sum >= t) {
                while(sum >= t) {
                    int len = R-L+1 ;
                    min_len = (len < min_len) ? len : min_len ;
                    sum = sum - a[L] ;
                    L++ ;
                }
            }
        }

        return (min_len > n) ? 0 : min_len ;
    }
}