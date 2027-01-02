class Solution {
    public int secondHighest(String s) {
        int l = -1;
        int sl = -1;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int a = ch - '0';
                if(a>l){
                    sl = l;
                    l=a;
                }else if(a>sl && a<l){
                    sl = a;
                }
            }
        }
        return sl;
    }
}