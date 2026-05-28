public class BuySellStock {
    public static void main(String[] args) {
        int a[]=new int[]{7,1,5,6,4};

        int min=Integer.MAX_VALUE;
        int profit=0;

        for(int i=0;i<a.length-1;i++){

            if(a[i]<min){
                min=a[i];   //sell-buy=profit
            } else if (a[i]-min>profit) {
                profit=a[i]-min;

            }
        }
        System.out.println(profit);
    }
}


// min
// profit=4,5