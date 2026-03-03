package Biweekly_ZSGS;

public class buy_and_Stock {
    public static void main(String[] args) {
        int[] prices = {7,1,5,3,6,4};
//        int max=0;
//        for(int i=0;i<prices.length;i++)
//        {
//            for(int j=i+1;j<prices.length;j++)
//            {
//                int diff=prices[j]-prices[i];
//                max=Math.max(diff,max);
//            }
//        }
//        System.out.println(max);

        int a=prices[0],max=Integer.MIN_VALUE;
        for(int j=1;j<prices.length;j++)
        {
            if(prices[j]<a)
            {
                a=prices[j];
            }
            else {
                int diff=prices[j]-a;
                max=Math.max(diff,max);
            }
        }
        System.out.println(max);
    }
}
