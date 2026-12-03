class Solution {
    public String reverseWords(String s) {
        // removed extra space
        int i=0;
        while(i<s.length() && s.charAt(i)==' ') i++;
        StringBuilder demo = new StringBuilder();
        while(i<s.length()){
            while(i<s.length() && s.charAt(i)!=' '){
                demo.append(s.charAt(i));
                i++;
            }
            if(i!=s.length()-1) demo.append(' '); 
            while(i<s.length() && s.charAt(i)==' ') i++;
        }
        //System.out.print(demo);

        String[] words = demo.toString().split(" ");
        reverse(words, 0, words.length-1);
        //System.out.println(Arrays.toString(words));

        StringBuilder xxx = new StringBuilder();
        for(String a:words){
            xxx.append(a);
            xxx.append(' ');
        }
        xxx.deleteCharAt(xxx.length()-1);
        return xxx.toString();
    }
    public void reverse(String[] words, int i, int j){
        while(i<j){
            String temp = words[i];
            words[i] = words[j];
            words[j] = temp;
            i++;
            j--;
        }
    }
}