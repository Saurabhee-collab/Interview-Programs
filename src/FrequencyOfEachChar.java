import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyOfEachChar {
    public static void main(String[] args) {
        String s= "Java concept of the day";

        Map<Character, Long> map = s.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(map);
        //o/p - { =4, a=3, c=2, d=1, e=2, f=1, h=1, J=1, n=1, o=2, p=1, t=2, v=1, y=1}  space is also counted

        // if we want to preserve order of element

        Map<Character, Long> map2 = s.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        System.out.println(map2);


    }
}
