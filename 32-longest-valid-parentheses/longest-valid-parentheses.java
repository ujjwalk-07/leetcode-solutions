class Solution {
    public int longestValidParentheses(String s) {
        int open = 0;
        int close = 0;
        int maxlength = 0;
        int maxLen = 0;
        for(int i = 0 ; i< s.length() ; i++){
            char ch = s.charAt(i);
            if(ch == '('){
                open++;

            }
            if(ch == ')'){
                close++;
            }
        
        
        if(open < close){
            //reset values
            close=0;
            open =0;
        }
        else if(close==open){
            maxLen = Math.max(maxLen , 2*close);
        }
        }
        open = 0;
        close = 0;

        //right to left
        for(int i = s.length()-1 ; i>=0 ; i--){
            char ch = s.charAt(i);
            if(ch=='('){
                open++;
            }
            else{
                close++;

            }
            if(open>close){
                //reset values
                open =0;
                close =0;

            }
            else if(close==open){
               maxlength = Math.max(maxlength,2*open);
            }
        }
        return Math.max(maxLen , maxlength);

    }
}