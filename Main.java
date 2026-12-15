import java.util.Stack;

class Main{

    public static int longestValidParentheses(String str) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        int maxLength = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == '(') {
                stack.push(i);
            } 
            else {
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                } 
                else {
                    int length = i - stack.peek();
                    maxLength = Math.max(maxLength, length);
                }
            }
        }

        return maxLength;
    }

    public static void main(String args[]){
        
        int result = longestValidParentheses("(()");
        System.out.println(result);
        result = longestValidParentheses(")()())");
        System.out.println(result);
        result = longestValidParentheses("");
        System.out.println(result);
    }
}