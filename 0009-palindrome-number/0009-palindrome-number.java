class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        if(x==0){
            return true;
        }
        int o=x;
        String s="";
        while(x>0){
            int m=x%10;
            s=s+m;
            x=x/10;
            
        }
        long p = Long.parseLong(s);
    if(o!=p){
            return false;
        }
return true;
      
    }
}