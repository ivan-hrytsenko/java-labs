package reflection;

import java.lang.reflect.Field;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        String literal = "Hello, world";
        changeString(literal, "Changed by reflection");

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String typed = scanner.nextLine();
            System.out.print("Enter a new value: ");
            String newValue = scanner.nextLine();
            changeString(typed, newValue);
        }
    }

    private static void changeString(String target, String newValue) throws Exception {
        System.out.println("Before: " + target);

        Field valueField = String.class.getDeclaredField("value");
        Field coderField = String.class.getDeclaredField("coder");
        valueField.setAccessible(true);
        coderField.setAccessible(true);

        valueField.set(target, valueField.get(newValue));
        coderField.set(target, coderField.get(newValue));

        System.out.println("After: " + target);
    }
}