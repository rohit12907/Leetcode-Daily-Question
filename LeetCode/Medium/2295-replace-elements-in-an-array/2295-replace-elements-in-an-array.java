class Solution {
    public int[] arrayChange(int[] nums, int[][] data) {

        HashMap<Integer, Integer> hm = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            hm.put(nums[i], i);
        }

        for (int[] row : data) {
            int oldVal = row[0];
            int newVal = row[1];

            int index = hm.get(oldVal);

            hm.remove(oldVal);
            hm.put(newVal, index);

            nums[index] = newVal;
        }

        return nums;
    }
}