
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        Stack<Integer> tempstack = new Stack<>();
        int[] result = new int[temperatures.length];

        for (int i = 0; i < temperatures.length; i++) {

            if (tempstack.isEmpty()) {
                tempstack.push(i);
            }

            else if (temperatures[i] > temperatures[tempstack.peek()]) {

                while (!tempstack.isEmpty() &&
                       temperatures[i] > temperatures[tempstack.peek()]) {

                    int s = tempstack.pop();
                    result[s] = i - s;
                }

                tempstack.push(i);
            }

            else if (temperatures[i] <= temperatures[tempstack.peek()]) {
                tempstack.push(i);
            }
        }

        return result;
    }
}
