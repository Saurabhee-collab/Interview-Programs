import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Java7Programs {
    public static void main(String[] args) {
        // 1. reverse string
        //2 palindrom
        //3. count vowel and consona
        //4. remove duplicate char
        // 5 count occurance of each

        String s="Saurabhee";
        String reverse="";

        //1. reverse
        for(int i=s.length()-1;i>=0;i--){
            reverse= reverse +s.charAt(i);
        }
        System.out.println("reverse is: "+reverse);

        //2. palindrom
        if(s.equals(reverse)){
            System.out.println("palindrom");
        }else{
            System.out.println("Not palindrom");
        }

        // 3. vowels {a,e,i,o,u}
        int vowel=0;
        int consonant=0;
        for(char ch:s.toCharArray()){
            if("aeiou".indexOf(ch)!= -1){
                vowel++;
            }else{
                consonant++;
            }
        }
        System.out.println("vowels are: "+vowel);
        System.out.println("con are: "+consonant);

        //4. count occurance
        Map<String, Long> map = Stream.of(s.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(map);
    }
}
