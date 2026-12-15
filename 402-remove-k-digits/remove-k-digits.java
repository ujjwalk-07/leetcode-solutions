class Solution {
    public String removeKdigits(String num, int k) {
        Deque<Character> st = new ArrayDeque<>();

        //apply monotonic pattern
        for(char ch : num.toCharArray()) {
            while(!st.isEmpty() && k>0 && st.peek() > ch){
                st.pop();
                k--;

            }
            //insert the current character 
            st.push(ch);
        }

        //2. agar kuch removals still pending hai to take care of it 
        while(k>0 && !st.isEmpty()){
            st.pop();
            k--;

        }

        //step3. build string then reverse and remove leading zero
        StringBuilder ans = new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.peek());
            st.pop();
        }
        //reverse string builder 
        ans.reverse();
        //remove leading zero
        int index = 0;
        while(index < ans.length() && ans.charAt(index) == '0'){
            index++;
        }
        String result = ans.substring(index);

        if(result.length() == 0 ){
            return "0";
        }
        else{
            return result ;
        }

    }
}