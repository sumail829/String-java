class ReverseInteger{
    static int reverseInt(int x){
        int m=x;
        int result=0;
        while(x!=0){
            int div=x%10;
            if (result > Integer.MAX_VALUE / 10 ||
                    (result == Integer.MAX_VALUE / 10 && div > 7)) {
                return 0;
            }

            if (result < Integer.MIN_VALUE / 10 ||
                    (result == Integer.MIN_VALUE / 10 && div < -8)) {
                return 0;
            }
            result=result*10+div;
           x=x/10;
        }
        return result;
    }
    public static void main(String[] args){
       System.out.print( reverseInt(-123));
    }
}
