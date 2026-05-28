import java.util.HashMap;
import java.util.Map;

public class LongestConsecutiveNumber {
    public static void main(String[] args) {
        int[]a=new int[]{100,1,200,2,3,4};

        int maxLength=calculateMaxLength(a);
        System.out.println("max length is: "+maxLength);
    }

    private static int calculateMaxLength(int[] a) {
        Map<Integer,Boolean> map=new HashMap<>();

        if(a.length==0){
            return  0;
        }
        // assume all elemnts are valid start
        for(int val:a){
            map.put(val,true);
        }

        // iterate map -keyset and check if key-1 elemnt present . if present set key as false. that means
        // it is not valid entry point

        for(int key:map.keySet()){
            if(map.containsKey(key-1)){
                map.put(key,false);
            }

        }


        // check key+1 value
        int max=1;

        for(int key:map.keySet()){
           if(map.get(key)){
               int currLength=1;
               int val=key+1;
               while (map.containsKey(val)){
                   currLength++;
                   val++;
               }
               max=Math.max(max,currLength);

           }

        }
        return max;
    }
}
