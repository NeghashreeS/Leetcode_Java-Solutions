class Solution {
    public int minFlips(int a, int b, int c) {
        int count =0;
        for(int i=0;i<32;i++){
            int b1=(a>>i)&1;
            int b2=(b>>i)&1;
            int b3=(c>>i)&1;
           if(b3==0){
            count+=b1+b2;
           }
           else{
            if(b1==0 && b2==0){
                count++;
            }
           }
        }
        return count;
    }
}