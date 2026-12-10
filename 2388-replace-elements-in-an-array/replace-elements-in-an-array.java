class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i], i);
        }
        for(int i=0;i<operations.length;i++){
            int oldVal = operations[i][0];
            int newVal = operations[i][1];
            if(map.containsKey(oldVal)){
                int idx = map.get(oldVal);
                nums[idx] = newVal;
                map.remove(oldVal);
                map.put(newVal, idx);
            }else{
                continue;
            }
        }
        return nums;
    }
}