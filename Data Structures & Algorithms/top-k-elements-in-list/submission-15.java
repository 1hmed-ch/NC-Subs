class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] res = new int[k];
        Map<Integer, Integer> freq = new HashMap<>();
        for(int i : nums){
            freq.put(i, freq.getOrDefault(i, 0) + 1);
        }

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[1] - a[1]);

        for(var entry : freq.entrySet()){
            maxHeap.offer(new int[]{entry.getKey(), entry.getValue()});
        }

        for(int i = 0; i < k; i++){
            res[i] = maxHeap.poll()[0];
        }

        return res;
    }
}
