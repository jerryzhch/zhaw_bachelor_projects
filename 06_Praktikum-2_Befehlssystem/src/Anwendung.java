import java.util.Scanner;

public class Anwendung {

    private static Parser parser;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello, give start sign");
        while ((!sc.nextLine().equals("start"))) {
            System.out.println("Hello, give start sign");
        }
        start(sc);
    }

    public static void start(Scanner sc) {
        parser = new Parser(sc);
        Befehl currentBefehl = parser.liefereBefehl();
        System.out.println(currentBefehl.gibBefehlswort());
    }
}
