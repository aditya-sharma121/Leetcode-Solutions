class Solution {
    public String replaceDigits(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isLetter(ch)){
                st.push(ch);
            }else{
                int digit = ch - '0';
                char prev = st.peek();
                char newchar  = (char)(prev + digit);
                st.push(newchar);
            }
        }
        StringBuilder ans = new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        return ans.reverse().toString();
    }
}