package inlamningsuppgift;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scan = new Scanner(System.in);
        Logic analyzer = new Logic();

        System.out.println("Skriv in din text. Avsluta med ordet 'stop':");

        while (!analyzer.stopRequested()) {
            String text = scan.nextLine();
            analyzer.processLine(text);
        }
        System.out.println("Antal rader: " + analyzer.getLineCount());
        System.out.println("Antal tecken: " + analyzer.getCharCount());
        System.out.println("Antal ord: " + analyzer.getWordCount());
        System.out.println("Längsta ordet: " + analyzer.getLongestWord());

        scan.close();
    }

}
