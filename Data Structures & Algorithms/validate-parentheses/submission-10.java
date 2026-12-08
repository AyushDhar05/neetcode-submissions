class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> mp = new HashMap<>();
        mp.put('}', '{');
        mp.put(']', '[');
        mp.put(')', '(');

        Deque<Character> stk = new ArrayDeque<>();

        for(char ch: s.toCharArray()) {
            if (mp.containsKey(ch)) {
                if(stk.isEmpty()) return false;
                else if (stk.peek() != mp.get(ch)) return false;
                else stk.pop();
            } else {
                stk.push(ch);
            }
        }

        return stk.isEmpty();
    }
}
