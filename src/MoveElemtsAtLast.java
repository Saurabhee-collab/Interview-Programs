import java.util.Arrays;

public class MoveElemtsAtLast {
    public static void main(String[] args) {
        int a[]=new int[]{0,1,1,0,1,0,1};
        int index=0;

        for(int i=0;i<a.length;i++){
            if(a[i]==1){
                a[index]=a[i];
                index++;
            }
        }

        while (index<a.length){
            a[index]=0;
            index++;
        }

        System.out.println(Arrays.toString(a));

    }
}
