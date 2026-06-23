import java.lang.reflect.Array;
import java.util.function.UnaryOperator;

public class ArrayMapper {

    public static <T> T[] arrayMapping(T[] array, UnaryOperator<T> function) {
        if (array == null) {
            return null;
        }

        @SuppressWarnings("unchecked")
        T[] result = (T[]) Array.newInstance(array.getClass().getComponentType(), array.length);

        for (int i = 0; i < array.length; i++) {
            result[i] = function.apply(array[i]);
        }

        return result;
    }
}
