import java.util.Map;

public class Main {
    public static void main(String[] args) {
        String[] words = {"apple", "banana", "apple", "orange", "banana", "apple"};
        Map<String, Integer> result = ElementsCounter.countElements(words);
        System.out.println(result); // {banana=2, orange=1, apple=3}

        // С null-значениями
        String[] withNull = {"a", null, "a", null, null};
        System.out.println(ElementsCounter.countElements(withNull)); // {null=3, a=2}
    }
}
