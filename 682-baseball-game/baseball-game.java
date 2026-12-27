class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> st = new ArrayDeque<>();
         for(int i =0;i<operations.length;i++){
        String ch = operations[i];
       
            if(ch.matches("-?\\d+")){
    st.push(Integer.parseInt(ch));
}
            else if(ch.equals("D")){
                int top = 2*st.peek();
                st.push(top);
            }
            else if(ch.equals("C")){
                st.pop();
            }
            else if(st.size() >= 2 && ch.equals("+")){
               int top1 = st.pop();
               int top2 = st.peek();

                  st.push(top1);
                  st.push(top1 + top2);
}

        }
        int total = 0;
        while(!st.isEmpty()){
    total += st.pop();
}
        return total;
    }

}