public class MissingNumber {

    public static void main(String[] args) {
        int []a=new int[]{1,2,3,5};
        int sum=0;

        for(int i=0;i<a.length;i++){
            sum=sum+a[i];
        }

        int totalSum= (a.length+1)*(a.length+2)/2;
        System.out.println(totalSum);
        System.out.println(sum);

        int missingNumber= totalSum-sum;
        System.out.println(missingNumber);
    }
}
