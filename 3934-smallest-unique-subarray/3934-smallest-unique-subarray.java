class Solution {
    private static final long BASE = 911382323L;
    private static final long MOD = 1_000_000_007L;
    public int smallestUniqueSubarray(int[] nums) {
        int n = nums.length;
        long[] prefixHash = new long[n + 1];
        long[] powBase = new long[n + 1];
        powBase[0] = 1L;
        for (int i = 0; i < n; i++) {
            prefixHash[i + 1] = (prefixHash[i] * BASE + nums[i]) % MOD;
            powBase[i + 1] = (powBase[i] * BASE) % MOD;
        }
        int lo = 1;
        int hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (hasUniqueSubarrayOfLength(mid, n, prefixHash, powBase)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
    private boolean hasUniqueSubarrayOfLength(
            int len, int n, long[] prefixHash, long[] powBase) {
        Map<Long, Integer> freq = new HashMap<>();
        for (int l = 0; l + len <= n; l++) {
            int r = l + len;
            long subHash = (prefixHash[r] - (prefixHash[l] * powBase[len]) % MOD + MOD) % MOD;
            freq.put(subHash, freq.getOrDefault(subHash, 0) + 1);
        }
        for (int count : freq.values()) {
            if (count == 1) {
                return true;
            }
        }
        return false;
    }
}