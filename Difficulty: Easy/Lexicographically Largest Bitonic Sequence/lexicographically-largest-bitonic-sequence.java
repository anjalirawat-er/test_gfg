class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        if ((n / 2) > r - l) {
            return new int[] {-1};
        }
        int offset = (n - (r - l + 1));
        int val = (offset > 0) ? (r - offset) : (r - 1);
        boolean inc = true;

        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {
            if (inc) {
                ans[i] = val++;

                if (val == r + 1) {
                    inc = false;
                    val = r - 1;
                }
            } else {
                ans[i] = val--;
            }
        }

        return ans;
    }
}