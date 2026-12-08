class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> stk = new ArrayDeque<>();
        for(String s: operations){
            if(s.equals("+")) {
                int top = stk.pop();
                int sum = top + stk.peek();
                stk.push(top); stk.push(sum);
            } else if (s.equals("D")) {
                stk.push(2*stk.peek());
            } else if (s.equals("C")) {
                stk.pop();
            } else {
                stk.push(Integer.valueOf(s));
            }
        }

        int res = 0;
        while(stk.size() > 0) res += stk.poll();

        return res;
    }
}