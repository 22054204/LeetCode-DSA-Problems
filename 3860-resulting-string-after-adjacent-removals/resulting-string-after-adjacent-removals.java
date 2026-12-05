class Solution {
    public String resultingString(String s) {
        Stack<Integer> stack = new Stack<>();
        int i=0;
        while(i<s.length()){
            int num = s.charAt(i)-'a';

            if(stack.isEmpty()){
                stack.push(num);
            }
            else if(!stack.isEmpty()){
                int x = stack.peek();
                if(x==(num-1+26)%26 || x==(num+1)%26){
                    stack.pop();
                }
                else{
                    stack.push(num);
                }
            }

            i++;
        }
        StringBuilder result = new StringBuilder();
        while(!stack.isEmpty()){
            char ch = (char)(stack.pop() + 'a');
            result.append(ch);
        }
        return result.reverse().toString();
    }
}