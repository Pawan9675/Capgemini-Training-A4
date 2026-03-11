import java.lang.reflect.Field;

class Emp {

    String name = "Sumit Khanna";
    int age = 22;
    String email = "xyz";
}

public class ReflectionAPI {

    public static void main(String[] args) throws Exception {

        Emp employee = new Emp();

        Class c = employee.getClass();

        Field[] fields = c.getDeclaredFields();

        for (Field f : fields) {
            System.out.println(f.getName() + " = " + f.get(employee));
        }
    }
}