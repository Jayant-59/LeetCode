class Solution {
    public int[] concatWithReverse(int[] a) {
        int n = a.length;
        int[] ans = new int[2 * n];
        for (int i = 0; i < n; i++) {
            ans[i] = a[i];
            ans[2 * n - 1 - i] = a[i]; 
        }
        return ans;
    }
}