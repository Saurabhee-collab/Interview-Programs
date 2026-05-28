import java.util.stream.IntStream;

public class PalindromString {
    public static void main(String[] args) {
        String s="madam";
        boolean result = IntStream.rangeClosed(0, s.length() / 2)
                .anyMatch(i -> s.charAt(i) == s.charAt(s.length() - i - 1));

        if(result){
            System.out.println("palindrom");
        }else{
            System.out.println("Not palindrom");
        }

        //char[] ch = s.toCharArray();

    }
}
