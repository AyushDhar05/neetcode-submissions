class Solution {
    public String addBinary(String a, String b) {
        int i = a.length() - 1, j = b.length() - 1;
        
        int carry = 0;
        StringBuilder sb = new StringBuilder();
        while(i>=0 || j>=0) {
            int curr = 0;
            if(i>=0 && a.charAt(i) == '1') curr++;
            if(j>=0 && b.charAt(j) == '1') curr++;
            if(carry>0) curr += carry;
            
            carry = curr / 2;
            curr %= 2;

            sb.append(curr);
        
            i--; j--;
        }

        if(carry > 0) sb.append(Integer.valueOf(carry));

        return sb.reverse().toString();
    }
}