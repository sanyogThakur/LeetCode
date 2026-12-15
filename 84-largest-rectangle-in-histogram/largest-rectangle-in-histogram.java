class Solution{
    public int largestRectangleArea(int[] heights){
        int n = heights.length;
        int NSE[] = new int[n];
        int PSE[] = new int[n];

        Stack<Integer> s1 = new Stack<>();
        Stack<Integer> s2 = new Stack<>();

        for(int i=n-1;i>=0;i--){
            int current = heights[i];
            while(!s1.isEmpty() && heights[s1.peek()] >= current){
                s1.pop();
            }

            if(s1.isEmpty()){
                s1.push(i);
                NSE[i] = n;
            }else{
                NSE[i] = s1.peek();
                s1.push(i);
            }
        }

        for(int i=0;i<n;i++){
            int current = heights[i];
            while(!s2.isEmpty() && heights[s2.peek()] >= current){
                s2.pop();
            }

            if(s2.isEmpty()){
                s2.push(i);
                PSE[i] = -1;
            }else{
                PSE[i] = s2.peek();
                s2.push(i);
            }
        }

        int max = 0;

        for(int i=0;i<n;i++){
            int height = heights[i];
            int width = NSE[i] - PSE[i] - 1;

            max = Math.max(max, height*width);
        }

        return max;
    }
}