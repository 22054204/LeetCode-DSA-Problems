class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
        }

        Arrays.sort(freq);
        int count = 0;
        for(int i=0;i<26;i++){
            if(freq[i]!=0) count++;
        }
        if(count<=k) return 0;

        int operations = 0;
        while(count>k){
            int i=26-count;
            while(i<26 && count>k){
                operations+=freq[i++];
                count--;
            }
        }
        return operations;
    }
}