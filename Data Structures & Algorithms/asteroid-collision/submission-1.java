class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();

        st.push(asteroids[0]);

        for(int i=1; i<asteroids.length; i++){
            if(!st.isEmpty() && asteroids[i]<0 && st.peek()>0){
                while(!st.isEmpty() && 
                        st.peek()>0 && 
                        Math.abs(asteroids[i])>st.peek()){
                            st.pop();
                }
                if(st.isEmpty() || st.peek()<0){
                    st.push(asteroids[i]);
                }else if(Math.abs(asteroids[i]) == st.peek()){
                    st.pop();
                }
            }else{
                st.push(asteroids[i]);
            }
        }

        int[] res = new int[st.size()];

        int i = st.size();
        while(i--!=0){
            res[i]=st.pop();
        }

        return res;
    }
}



// public class Solution {
//     public int[] AsteroidCollision(int[] asteroids) {
        
//     }
// }