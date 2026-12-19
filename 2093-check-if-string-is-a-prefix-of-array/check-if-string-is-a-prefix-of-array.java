class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String[] prefix = new String[words.length];
        prefix[0] = words[0];
        StringBuilder sb = new StringBuilder();
        for(int i=1;i<prefix.length;i++){
            sb.append(prefix[i-1]);
            sb.append(words[i]);
            prefix[i] = sb.toString();
            sb.setLength(0);
        }
        for(int i=0;i<prefix.length;i++){
            if(prefix[i].equals(s)) return true;
        }
        return false;
    }
}