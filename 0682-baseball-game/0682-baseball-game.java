class Solution {
    public int calPoints(String[] operations) {
        int[] st = new int[operations.length];
        int top=-1;
        for(int i=0;i<operations.length;i++){
            String s = operations[i];
            if(s.equals("C")){
                top--;
            }else if(s.equals("D")){
                st[++top] = st[top-1]*2;
            }else if(s.equals("+")){
                st[++top] = st[top-1]+st[top-2];
            }else{
                st[++top] = Integer.parseInt(s);
            }
        }
        int sum=0;
        for(int i=0;i<=top;i++){
            sum += st[i];
        }
        return sum;
    }
}