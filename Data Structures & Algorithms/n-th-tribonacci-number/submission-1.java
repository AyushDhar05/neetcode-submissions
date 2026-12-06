class Solution {
    public int tribonacci(int n) {
        if(n==0) return 0;
        if(n<=2) return 1;
        
        int[] tab = new int[n+1];

        tab[1] = 1; tab[2] = 1;
        for(int i = 3; i <= n; i++) {
            tab[i] = tab[i-1] + tab[i-2] + tab[i-3];
        }

        return tab[n];
    }
}