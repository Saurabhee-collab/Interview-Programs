import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class NumerOfCharachters {
    public static void main(String[] args) {
        String s="aabbbccvvarra";
        //output=a2b3c2v2a1rr2a1
        List<String> l=new ArrayList<>();

        char [] ch=s.toCharArray();
        int count=0;

        for(int i=0;i<s.length();i++){
            count++;
            if(ch[i]!=ch[i+1]){
                l.add("" + ch[i] + count);
                count=0;
            }
        }
        System.out.println(l);

        int a[]=new int[]{1,2,3,4,5,6,7,8,9,10};
        Set<Integer> set=new HashSet<>();
        for(int n : a){
            set.add(n);
        }

    }
}
