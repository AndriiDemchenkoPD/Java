package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TestAutomaton automaton = new TestAutomaton();

        // 1. Демонстрація на прикладах з умови та кейсах із зірочкою
        String[] samples = {"abcTESTabc", "abcTES", "TTEST", "TETEST", "abcdef"};
        System.out.println("--- Приклади роботи автомата ---");
        for (String sample : samples) {
            System.out.println("\"" + sample + "\" -> " + automaton.processString(sample));
        }

        // 2. Інтерактивне введення власного рядка з консолі
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nВведіть рядок для перевірки: ");
        String userInput = scanner.nextLine();

        TestAutomaton.State result = automaton.processString(userInput);
        System.out.println("Кінцевий стан: " + result);
    }
}
