import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class SumOfallDigits {
    public static void main(String[] args) {
        int a=12345;
        //IntStream.of(a).collect(Collectors.summingInt());

        Integer sum = Stream.of(String.valueOf(a).split("")).collect(Collectors.summingInt(Integer::parseInt));
        System.out.println(sum);

    }
}
