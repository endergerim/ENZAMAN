package enzaman;

import java.util.Scanner;

public class ConsoleReader {
    private Scanner scanner;

    public ConsoleReader() {
        scanner = new Scanner(System.in);
    }

    public String readLine(String message) {
        System.out.println(message);
        return scanner.nextLine();
    }
}