import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Translator translator = new Translator();

        translator.addWordPair("hello", "привіт");
        translator.addWordPair("world", "світ");
        translator.addWordPair("java", "джава");
        translator.addWordPair("program", "програма");

        System.out.println("Початковий словник: " + translator.getDictionary());

        System.out.print("Скільки нових пар слів бажаєте додати? ");
        int count = 0;
        try {
            count = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Некоректне число, нові слова не додаватимуться.");
        }

        for (int i = 0; i < count; i++) {
            System.out.print("Введіть англійське слово: ");
            String en = scanner.nextLine();
            System.out.print("Введіть український переклад: ");
            String ua = scanner.nextLine();
            translator.addWordPair(en, ua);
        }

        System.out.print("Введіть фразу англійською для перекладу: ");
        String phrase = scanner.nextLine();

        String translated = translator.translatePhrase(phrase);
        System.out.println("Переклад українською: " + translated);

        scanner.close();
    }
}