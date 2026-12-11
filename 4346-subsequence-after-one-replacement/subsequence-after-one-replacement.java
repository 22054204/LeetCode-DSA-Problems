class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        if(m>n) return false;

        int[] prefix = new int[s.length()];
        int[] suffix = new int[s.length()];
        Arrays.fill(prefix, -1);
        Arrays.fill(suffix, -1);
        
        int i=0;
        int j=0;
        while(i<s.length() && j<t.length()){
            if(s.charAt(i)==t.charAt(j)){
                prefix[i] = j;
                i++;
                j++;
            }else{
                j++;
            }
            if(i==m) return true;
        }
        i=m-1;
        j=n-1;
        while(i>=0 && j>=0){
            if(s.charAt(i)==t.charAt(j)){
                suffix[i] = j;
                i--;
                j--;
            }else{
                j--;
            }
        }

        for(i=0;i<m;i++){
            int left = (i == 0) ? -1 : prefix[i-1];
            int right = (i == m-1) ? n : suffix[i+1];
            
            if(i != 0 && left == -1) continue;
            if(i != m-1 && right == -1) continue;
            if(right-left>1) return true;
        }
        return false;
    }
}