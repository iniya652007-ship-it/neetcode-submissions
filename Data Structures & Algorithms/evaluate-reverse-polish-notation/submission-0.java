class Solution {
    public int evalRPN(String[] tokens) {

        Stack<Integer> stacks = new Stack<>();

        for (int i = 0; i < tokens.length; i++) {

            if (tokens[i].equals("+") || tokens[i].equals("-") ||
                tokens[i].equals("*") || tokens[i].equals("/")) {

                int b = stacks.pop();
                int a = stacks.pop();

                if (tokens[i].equals("+"))
                    stacks.push(a + b);

                else if (tokens[i].equals("-"))
                    stacks.push(a - b);

                else if (tokens[i].equals("*"))
                    stacks.push(a * b);

                else if (tokens[i].equals("/"))
                    stacks.push(a / b);
            }
            else {
                stacks.push(Integer.parseInt(tokens[i]));
            }
        }

        return stacks.pop();
    }
}
