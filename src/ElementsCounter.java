import java.util.HashMap;
import java.util.Map;

public class ElementsCounter<T> {
    public static <T> Map<T, Integer> countElements(T[] arr) {

        Map<T, Integer> map = new HashMap<>();
        if (arr == null) return map;

        for (T element : arr) {
            map.merge(element, 1, Integer::sum);
        }
        return map;
    }
}
