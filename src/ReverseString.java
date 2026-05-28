import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ReverseString {
    public static void main(String[] args) {
        String s="hello world";

        String reverseString = Stream.of(s.split(" "))
                .map(word -> new StringBuilder(word).reverse())
                .collect(Collectors.joining(" "));
        System.out.println("reverse each word: "+reverseString);

        String reverseWord= Stream.of(s.split(" "))
                .reduce("",(a,b)->b +" " +a);
        System.out.println(reverseWord);
    }
}
