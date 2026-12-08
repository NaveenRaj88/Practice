package Easy;

public class BuyAndSellStock {

        void main(){
            int[] array = new int[]{7,1,5,3,6,4};
            System.out.println(maxProfit(array));
            array = new int[]{7,6,4,3,1};
            System.out.println(maxProfit(array));
        }

    public int maxProfit(int[] prices) {
        int profit = 0;
        int start =0, end=1;

        for(start =0; end< prices.length; end++){
            if(prices[start] > prices[end]){
                start =end;
                continue;
            }
            profit = Math.max(profit, prices[end]-prices[start]);

        }
        return profit;
    }
}
