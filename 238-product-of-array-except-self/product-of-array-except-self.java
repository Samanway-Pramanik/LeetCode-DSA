import java.util.ArrayList;
import java.util.Arrays;

class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int[] a = nums ;
        int n = a.length ;
        int[] ans = new int[n] ;

        ArrayList<Integer> A = new  ArrayList<>() ;

        int t_p = 1 ;

        int z = 0 ;
        for(int i=0; i<n ; i++) {
            if(a[i] == 0) {
                //t_p = t_p * 1 ;
                z++ ;
                A.add(i) ;
            }
            else {
                t_p = t_p * a[i] ;
            }
        }

        if(z > 1) {
            Arrays.fill(ans, 0);
        }
        
        else if(z != 0) {
            Arrays.fill(ans, 0);

            for(int i=0; i<A.size(); i++) {
                ans[A.get(i)] = t_p ;
            }
        }
        else if(z == 0) {
            for(int i=0; i<n; i++) {
                ans[i] = t_p/a[i] ;
            }
        }
        

        return  ans ;
    }
}