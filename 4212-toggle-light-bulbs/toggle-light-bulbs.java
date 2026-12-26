class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[101];
        for(int i=0;i<bulbs.size();i++) arr[bulbs.get(i)]++; bulbs.clear();
        for(int i=0;i<101;i++) if(arr[i]%2==1) bulbs.add(i);
        return bulbs;
    }
}