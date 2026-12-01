class Solution {
    public String interpret(String command) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<command.length();i++){
            if(command.charAt(i)==')'){
                continue;
            }
            else if(command.charAt(i)!='('){
                sb.append(command.charAt(i));
            }else{
                if(command.charAt(i+1)==')'){
                    sb.append('o');
                    i++;
                }
            }
        }
        return sb.toString();
    }
}