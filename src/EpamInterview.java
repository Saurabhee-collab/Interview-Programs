import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Stream;

public class EpamInterview {
    public static void main(String[] args) {
        String s=" I am saurabhee wandhekar12";

        Stream<String> abc = Arrays.stream(s.split("\\s+"));
        System.out.println(" stream is=" + abc);

        String result = Arrays.stream(s.split("\\s+"))
                .sorted(Comparator.comparingInt(String::length).reversed())
                .skip(1)
                .findFirst()
                .orElse(null);

        int a[]=new int[]{1,2,3,4,5};
        int k=3;
        int b[] = new int[a.length];

         //b[0]=a[0];
        int index = 0;
        for(int i=0;i<a.length;i++){
            int n=0;
            int j=0;
            if(i<k){
                n=i+1;
                j=0;
            }else{
                j=i-k;
                n=j+4;
                if(n > a.length) {
                    n = n-2;
                }
            }
            int sum = 0;
            for(;j<n;j++){
                sum += a[j];

            }
            b[index++] = sum;

            System.out.println(sum);
        }




    }
}
