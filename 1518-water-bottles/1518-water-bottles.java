class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        
        int totalfull=numBottles;
        int khaali=numBottles;
        while(khaali>=numExchange){

            int nayifull=khaali/numExchange;
            totalfull+=nayifull;
            int remkaali=khaali%numExchange;
            khaali=remkaali+nayifull;

        }
      return totalfull;
    }
}
