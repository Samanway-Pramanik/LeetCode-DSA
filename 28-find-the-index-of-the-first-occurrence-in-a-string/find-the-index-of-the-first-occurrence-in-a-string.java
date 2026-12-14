class Solution {
    public int strStr(String haystack, String needle) {
        String h = haystack ;
        String ne = needle ;
         
        int n = h.length() ;
        int x = ne.length() ;

        int L =0;
        int R = L+x-1 ;
        boolean flag = true ;

        while(R<n) {
            if(h.substring(L, R+1).equals(ne)) {
                flag = false ;
                return L ;
            }
            L++ ;
            R++;
        }
        return -1 ;
    }
}