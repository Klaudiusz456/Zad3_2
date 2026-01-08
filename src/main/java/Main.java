import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Podaj tekst: ");
        String tekst = sc.nextLine();

        String wynik = "";

        for (char c : tekst.toCharArray()) {
            if (Character.isUpperCase(c)) {
                wynik += Character.toLowerCase(c);
            } else if (Character.isLowerCase(c)) {
                wynik += Character.toUpperCase(c);
            } else {
                wynik += c;
            }
        }

        System.out.println("Wynik: " + wynik);
    }
}
