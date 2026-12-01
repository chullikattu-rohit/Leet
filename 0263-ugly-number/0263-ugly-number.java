class Solution {
    public boolean isUgly(int n) {
        // base condition
        if(n==0)
            return false;
        // checking to see if after division by 2,3,5, anything else other than 1 remains
        int[] factors = {2,3,5};
        for(int f : factors){
            while(n%f == 0){
                n /= f;
            }
        }
        if(n==1)
            return true;
        else 
            return false;

    }
}