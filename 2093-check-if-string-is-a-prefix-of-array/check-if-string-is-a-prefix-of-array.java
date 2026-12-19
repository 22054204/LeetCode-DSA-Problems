class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String[] prefix = new String[words.length];
        prefix[0] = words[0];
        for(int i=1;i<prefix.length;i++){
            prefix[i] = prefix[i-1]+words[i];
        }
        for(int i=0;i<prefix.length;i++){
            if(prefix[i].equals(s)) return true;
        }
        return false;
    }
}