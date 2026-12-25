class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> st = new ArrayDeque<>();
        for(int ast : asteroids){
            if(ast>0){
                st.push(ast);
            }
                else if(ast<0){
                    if(st.isEmpty()){
                        st.push(ast);
                    }
                    else if(!st.isEmpty() && st.peek()<0){
                        st.push(ast);
                    }
                    else{
                        //1st entity -- +ve st.peek()
                        //2nd entity -- -ve ast
                        boolean destroyed = false ;
                        while(!st.isEmpty() && ast <0 && st.peek()>0){
                            if(st.peek()<-ast){
                                //-ve bcz bs value compare krna 
                                //st.peek() explode krdega 
                                st.pop();
                                continue;
                            }
                            else if(st.peek()>-ast){
                                //ast destoyed 
                                //no need to insert ast in stack 
                                destroyed = true;
                                //no need to check other elements in the stack 
                                break; 
                            }
                            else{
                                //st.peek()==-ast
                                //dono asteroid explode 
                                st.pop();
                                destroyed = true;
                                //no need to check other elements in the stack 
                                break;
                            }
                        }
                        if(destroyed == false){
                            // ast destroy nahi hua 
                            st.push(ast);
                        }
                    }
                    

                    }
                    
                   
                }
                int[] ans = new int[st.size()];
                    for(int i = st.size()-1;i>=0;i--){
                        ans[i]=st.pop();
            }
            return ans;
            
           
        }
    }
