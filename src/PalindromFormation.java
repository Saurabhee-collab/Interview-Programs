import java.util.HashMap;
import java.util.Map;

public class PalindromFormation {
    public static void main(String[] args) {
        String s= "damam"; //"banglore";

        Map<Character,Integer> map=new HashMap<>();

        // count fre of each

        for(char ch:s.toCharArray()){
            map.put(ch, map.getOrDefault(ch,0)+1);
        }

        System.out.println(map);

        // check odd values

        int oddCount=0;
        for(int val:map.values()){
            if(val %2 !=0){
                oddCount++;
            }
        }

        if(oddCount<=1){
            System.out.println("can form palindrom");
        }else{
            System.out.println("No palindrom possibility");
        }
    }
}
