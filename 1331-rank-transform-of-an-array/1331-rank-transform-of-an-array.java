class Solution {
    public int[] arrayRankTransform(int[] arr) {
        if(arr.length == 0){
            return new int[0];
        }

        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        Map<Integer, Integer> rankMap = new HashMap<>();
        int rank = 1;
        for(int val : sorted){
            if (!rankMap.containsKey(val)){
                rankMap.put(val, rank++);
            }
        }
        int[] ans = new int[arr.length];
        for(int i = 0; i < arr.length; i++){
            ans[i] = rankMap.get(arr[i]);
        }
        return ans;
    }
}