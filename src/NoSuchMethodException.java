import java.lang.reflect.Method;

public class NoSuchMethodException {
    public static void main(String[] args) {
        try {
            // This will throw NoSuchMethodException since there's no method with this name
            Method method = NoSuchMethodException.class.getMethod("nonExistentMethod");
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }
}
