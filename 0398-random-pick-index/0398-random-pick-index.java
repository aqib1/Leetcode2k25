class Solution {
private final Map<Integer, List<Integer>> valueIndexes;
    private final Random rand;
    public Solution(int[] nums) {
        this.rand = new Random();
        this.valueIndexes = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
           if(!valueIndexes.containsKey(nums[i])) {
               valueIndexes.put(nums[i], new ArrayList<>(List.of(i)));
           } else {
               valueIndexes.get(nums[i]).add(i);
           }
        }
    }

    public int pick(int target) {
        int l = valueIndexes.get(target).size();
        return valueIndexes.get(target).get(rand.nextInt(l));
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(nums);
 * int param_1 = obj.pick(target);
 */