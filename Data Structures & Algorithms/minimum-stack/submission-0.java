
class MinStack {

    java.util.Stack<Integer> st = new java.util.Stack<>();
    java.util.Stack<Integer> min = new java.util.Stack<>();

    public MinStack() {
    }

    public void push(int val) {
        st.push(val);

        if (min.isEmpty() || val <= min.peek()) {
            min.push(val);
        }
    }

    public void pop() {
        if (st.peek().equals(min.peek())) {
            min.pop();
        }
        st.pop();
    }

    public int top() {
        return st.peek();
    }

    public int getMin() {
        return min.peek();
    }
}


