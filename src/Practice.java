import java.sql.Array;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Practice {

    public static void main(String[] args) {
        String str = "programming";

        Map<Character,Long> map =  str.chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        Character num = map.entrySet().stream().
                filter(i -> i.getValue() == 1)
                .map(i -> i.getKey()).findFirst().get();
        System.out.println(num);



    }
}
