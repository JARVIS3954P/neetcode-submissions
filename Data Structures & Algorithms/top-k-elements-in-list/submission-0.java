class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        // Step 1: Build frequency map
        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // Step 2: Store frequencies in an array
        int[] frequencies = new int[freq.size()];

        int index = 0;
        for (int value : freq.values()) {
            frequencies[index++] = value;
        }

        // Step 3: Sort frequencies in ascending order
        Arrays.sort(frequencies);

        // Step 4: Retrieve top K elements
        int[] result = new int[k];
        int pos = 0;

        for (int i = frequencies.length - 1; i >= 0 && pos < k; i--) {

            int targetFreq = frequencies[i];

            for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {

                if (entry.getValue() == targetFreq) {
                    result[pos++] = entry.getKey();

                    // Remove the matched entry safely
                    freq.remove(entry.getKey());
                    break;
                }
            }
        }

        return result;
    }
}
