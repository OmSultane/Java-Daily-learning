package DSA.Maths;

class Solution {
    public int reverse(int x) {
        int revNum = 0;

        while(x != 0){
            
            int temp = x % 10;
            
            revNum = revNum*10+temp;

            x = x / 10;
        }

        return revNum;
        // return  0;
    }
}