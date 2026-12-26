class Solution {
    public static void findprevsmallerindex(int arr[] , int prev[]){
        //next smaller -- rigth to left 
        //prev smaller -- left to right 
        Deque <Integer> st = new ArrayDeque<>();
        for(int i=0;i<arr.length;i++){
            //useless element remove
            int currindex = i;
            while(!st.isEmpty() && arr[st.peek()] >= arr[currindex]){
                st.pop();
            }
            if(st.isEmpty()){
                prev[i]= -1;
            }
            else{
                //stack ke top par usefull element ka index  hai 
                prev[i]= st.peek(); 
            }
            st.push(currindex);
        }

    }

     public static void findnextsmallerindex(int arr[] , int next[]){
        //next smaller -- rigth to left 
        //prev smaller -- left to right 
        Deque <Integer> st = new ArrayDeque<>();
        int n = arr.length;
        for(int i=arr.length-1;i>=0;i--){
            //useless element remove
            int currindex = i;
            while(!st.isEmpty() && arr[st.peek()] >= arr[currindex]){
                st.pop();
            }
            if(st.isEmpty()){
                next[i]= n;
            }
            else{
                //stack ke top par usefull element ka index  hai 
                next[i]= st.peek(); 
            }
            st.push(currindex);
        }

    }
    public int largestRectangleArea(int[] arr) {
        int prev[] = new int[arr.length];
        int next[] = new int[arr.length];

        findprevsmallerindex(arr,prev);
        findnextsmallerindex(arr,next);

        int maxarea = -1;
        for(int i=0;i<arr.length;i++){
            int height = arr[i];
            int width = next[i]-prev[i]-1;
            int area = height*width;
             maxarea = Math.max(maxarea,area);
        }
return maxarea;
    }
}