class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] prevSmaller = new int[n];
        int[] nextSmaller = new int[n];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < heights.length; i++) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i])
                stack.pop();
            if (stack.isEmpty())
                prevSmaller[i] = -1;
            else
                prevSmaller[i] = stack.peek();
            stack.push(i);
        }

        stack.clear();
        for (int i = heights.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i])
                stack.pop();
            if (stack.isEmpty())
                nextSmaller[i] = heights.length;
            else
                nextSmaller[i] = stack.peek();
            stack.push(i);
        }
        int maxArea = 0, area = 0;
        for (int x = 0; x < heights.length; x++) {
            area = (heights[x] * (nextSmaller[x] - prevSmaller[x] - 1));
            maxArea = Math.max(area, maxArea);
        }
        return maxArea;
    }
}
