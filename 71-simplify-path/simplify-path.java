class Solution {
    public String simplifyPath(String path) {
        Deque<String> st = new ArrayDeque<>();
        String[] parts= path.split("/");
        for(String part : parts ){
            if(part.isEmpty()){
                continue ;
            }
            if(part.equals(".")){
                continue ;
            }
            if(part.equals("..") && !st.isEmpty()){
                st.pop();

            }
            else if(part.equals("..") && st.isEmpty()){
                continue;

            }
            else{
                st.push(part);
            }
        }
        if(st.isEmpty()){
            return "/";
        }
        else{
            StringBuilder ans = new StringBuilder();
            while(!st.isEmpty()){
                 ans.append("/");
                ans.append(st.removeLast());
               
             //   st.pop();

            }

        
        return ans.toString();
        }
    }
}