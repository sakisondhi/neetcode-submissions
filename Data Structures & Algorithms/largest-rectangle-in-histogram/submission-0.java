class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> st = new Stack<>();
        int[] leftShortest = new int[heights.length];
        int[] rightShortest = new int[heights.length];

        st.push(0);

        leftShortest[0]=-1;
        for(int i=1; i<heights.length; i++){
            while(!st.isEmpty() && heights[st.peek()] >= heights[i]){
                st.pop();
            }
            if(st.isEmpty()){
                leftShortest[i]=-1;
            }else{
                leftShortest[i] = st.peek();
            }
            st.push(i);
        }

        st = new Stack<>();
        st.push(heights.length-1);
        rightShortest[heights.length-1]= heights.length;
        for(int i=heights.length-2; i>=0; i--){
            while(!st.isEmpty() && heights[st.peek()] >= heights[i]){
                st.pop();
            }
            if(st.isEmpty()){
                rightShortest[i]=heights.length;
            }else{
                rightShortest[i] = st.peek();
            }
            st.push(i);
        }

        int max=0;

        for(int i=0; i<heights.length; i++){
            // System.out.println(i + " rightShortest " + rightShortest[i]
            //                      + " leftShortest " + leftShortest[i]
            //                      + " heights " + heights[i]
            //                      + "cal " + (rightShortest[i]-leftShortest[i]-1)*heights[i]);
            max = Math.max(max, (rightShortest[i]-leftShortest[i]-1)*heights[i]);
        }

        return max;
    }
}
