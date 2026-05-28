import java.util.Arrays;

public class TwoSumProblem {
    public static void main(String[] args) {
        int a[]=new int[]{2,7,11,15};
        int target=13;

        int[]sumArray=m1(a, target);

        for(int i=0;i<sumArray.length;i++){
            System.out.println("arry index is: "+sumArray[i]);
        }


    }

    private static int[] m1(int[] a, int target) {
        int i=0;
        int j= a.length-1;

        while (i<j){
            if(a[i]+ a[j]== target){
                return new int[]{i,j};
            }if(a[i]+ a[j]> target){
                j--;
            }if(a[i]+ a[j]< target)
            i++;
        }
        return a;
    }
}
