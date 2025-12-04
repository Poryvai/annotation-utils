package app;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

public class ReflectionDemo {

    public static void main(String[] args) {
        ArrayUtils arrayUtils = new ArrayUtils();
        Class<?> arrayUtilsClass = arrayUtils.getClass();

        Method[] methods = arrayUtilsClass.getMethods();
        System.out.println("Class methods " + arrayUtilsClass.getName() + ":");

        for (Method method : methods) {
            if (method.isAnnotationPresent(Author.class) && method.isAnnotationPresent(MethodInfo.class)) {
                Author authorInfo = method.getAnnotation(Author.class);
                MethodInfo methodInfo = method.getAnnotation(MethodInfo.class);

                System.out.println("\t  About method: ");
                System.out.println("\t  - Method name: " + method.getName());
                System.out.println("\t  - Return type (from annotation): " + methodInfo.returnType());
                System.out.println("\t  - Return type (actual): " + method.getReturnType());
                System.out.println("\t  - Method params - " + Arrays.toString(method.getParameters()));
                System.out.println("\t  - Description: " + methodInfo.description());
                System.out.println("\t  About author:");
                System.out.println("\t  - Name: " + authorInfo.firstName() + " " + authorInfo.lastName());
                if (!authorInfo.email().isEmpty()) {
                    System.out.println("\t  - Email: " + authorInfo.email());
                }
                System.out.println("\t");
            }
        }
    }
}
