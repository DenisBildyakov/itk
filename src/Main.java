import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        String[] words = {"hello", "world", "java"};
        String[] upperWords = ArrayMapper.arrayMapping(words, String::toUpperCase);
        System.out.println(Arrays.toString(upperWords)); // [HELLO, WORLD, JAVA]

        Integer[] numbers = {1, 2, 3, 4};
        Integer[] squares = ArrayMapper.arrayMapping(numbers, x -> x * x);
        System.out.println(Arrays.toString(squares)); // [1, 4, 9, 16]
    }
}
