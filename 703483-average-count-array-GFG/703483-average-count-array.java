class Solution {
    public int[] countArray(int[] arr, int x) {

        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int a : arr) {
            map.put(a, map.getOrDefault(a, 0) + 1);
        }

        for (int a : arr) {
            int avg = (x + a) / 2;

            if (map.containsKey(avg)) {
                list.add(map.get(avg));
            } else {
                list.add(0);
            }
        }

        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna