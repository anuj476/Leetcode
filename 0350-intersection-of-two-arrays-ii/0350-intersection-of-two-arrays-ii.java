class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        List<Integer> a = new ArrayList<>();
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int n = nums1.length;
        int m = nums2.length;
        int i = 0, j = 0;
        while (i < n && j < m) {
            if (nums1[i] == nums2[j]) {
                a.add(nums1[i]);
                i++;
                j++;
            } else if (nums1[i] < nums2[j]) {
                i++;
            } else {
                j++;
            }
        }
        int[] r = new int[a.size()];
        for (int k = 0; k < r.length; k++) r[k] = a.get(k);
        return r;
    }
}