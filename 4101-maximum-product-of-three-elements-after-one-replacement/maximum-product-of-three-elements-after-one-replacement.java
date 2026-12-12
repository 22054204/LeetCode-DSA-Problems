class Solution {
    public long maxProduct(int[] nums) {

        int a_max = Integer.MIN_VALUE;
        int b_max = Integer.MIN_VALUE;

        int a_min = Integer.MAX_VALUE;
        int b_min = Integer.MAX_VALUE;

        for(int i=0;i<nums.length;i++){
            if(nums[i]>=a_max){
                b_max = a_max;
                a_max = nums[i];
            }else if(nums[i]<a_max && nums[i]>b_max){
                b_max = nums[i];
            }

            if(nums[i]<=a_min){
                b_min = a_min;
                a_min = nums[i];
            }else if(nums[i]>a_min && nums[i]<b_min){
                b_min = nums[i];
            }
        }
        long x1 = (long)a_max*b_max;
        long x2 = (long)a_min*b_min;
        long x3 = (long)a_min*a_max;
        x1 *= (x1 < 0) ? -1e5 : 1e5;
        x2 *= (x2 < 0) ? -1e5 : 1e5;
        x3 *= (x3 < 0) ? -1e5 : 1e5;

        // System.out.println(a_min+" "+b_min);
        // System.out.println(a_max+" "+b_max);
        // System.out.println(x1+" "+x2+" "+x3);

        return Math.max(x1, Math.max(x2, x3));
    }
}