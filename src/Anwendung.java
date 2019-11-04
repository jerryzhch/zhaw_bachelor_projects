import java.util.Scanner;

public class Anwendung {

    private static Parser parser;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello, give start sign");
        while((!sc.nextLine().equals("start"))){
            System.out.println("Hello, give start sign");
        }
        start();
    }

    public static void start() {
        parser = new Parser();
        parser.liefereBefehl();
    }
}
