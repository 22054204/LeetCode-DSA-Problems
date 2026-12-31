class Solution {
    public int numberOfEmployeesWhoMetTarget(int[] hours, int target) {
        int result = 0;
        for(int num:hours) if(num>=target) result++;
        return result;
    }
}