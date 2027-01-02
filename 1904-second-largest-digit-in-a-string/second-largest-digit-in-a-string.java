class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int sec_largest = -1;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            int ascii = (int) ch;

            // lowercase alphabets a to z -> ascii => 97 to 122
            // numbers 0 to 9 -> ascii => 47 to 57
            if(ascii<97){
                if(ascii>largest){
                    sec_largest = largest;
                    largest = ascii;
                }else if(ascii<largest && ascii>sec_largest){
                    sec_largest = ascii;
                }
            }
        }
        return sec_largest==-1?sec_largest:sec_largest-'0';
    }
}