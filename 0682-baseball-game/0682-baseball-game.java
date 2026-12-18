import java.util.*;

class Solution {
    public int calPoints(String[] operations) {

        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < operations.length; i++) {

            if(operations[i].equals("C")) {
                st.pop();
            }

            else if(operations[i].equals("D")) {
                int a = st.peek();
                st.push(a * 2);
            }

            else if(operations[i].equals("+")) {
                int d = st.pop();
                int e = st.pop();

                int t = d + e;

                st.push(e);
                st.push(d);
                st.push(t);
            }

            else {
                st.push(Integer.parseInt(operations[i]));
            }
        }

        int sum = 0;

        while(!st.isEmpty()) {
            sum += st.pop();
        }

        return sum;
    }
}