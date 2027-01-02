class Solution {
    public boolean isPalindrome(int x) {
         int temp = x;
         int res = 0;
         if(x<0){
            return false;
         }
         if(x==0){
            return true;
         }
        while(x>0){
       
        int div = x%10; 
        
         res = res*10 + div;
        x=x/10;
        }
        if(res==temp){
            return true;
        }
        else{
            return false;
        }
        }
    
    
}