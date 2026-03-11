import java.util.function.Function;

public class FunctionExample {
    static void main(String[] args) {
        Function<String, String> func = str -> str.substring(0, 2).toUpperCase();

        String result = func.apply("pawan");
        System.out.println(result);
    }
}
