class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> stk = new Stack();
        for (int index =0; index<s.length(); index++){
            char temp = s.charAt(index);
            if (!stk.isEmpty()&&stk.peek() == temp)
                stk.pop();
            else stk.push(temp);
        }
        StringBuilder sb = new StringBuilder();
        while (!stk.isEmpty())sb.append(stk.pop());
        return sb.reverse().toString();
    } 
}