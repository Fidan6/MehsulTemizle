//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String product = "  alma  ";

        String cleaned =product.trim();

        String upper =product.toUpperCase();

        int len =cleaned.length();

        char first = cleaned.charAt(0);
        char last = cleaned.charAt(len-1);

        System.out.println("Təmizlənmiş ad: " + cleaned);
        System.out.println("Böyük hərflərlə: " + upper);
        System.out.println("Uzunluq: " + len);
        System.out.println("İlk hərf: " + first);
        System.out.println("Son hərf: " + last);
    }
}