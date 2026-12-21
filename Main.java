import java.io.BufferedReader;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Main {
    private static final BufferedReader input = new BufferedReader(
            new InputStreamReader(System.in, StandardCharsets.UTF_8));

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.out.println("=== Хрестики-нулики ===");
        try {
            menu();
        } catch (EOFException e) {
            System.out.println("\nВведення завершено. Гру закрито.");
        } catch (IOException e) {
            System.out.println("\nПомилка читання: " + e.getMessage());
        }
    }

    private static int readNumber(String prompt) throws IOException, GameError {
        System.out.print(prompt);
        String text = input.readLine();
        if (text == null) {
            throw new EOFException();
        }
        text = text.strip();
        if (text.isEmpty()) {
            throw new GameError("Ви нічого не ввели.");
        }
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new GameError("Введіть ціле число в межах типу int.");
        }
    }

    private static void menu() throws IOException {
        while (true) {
            try {
                int choice = readNumber("1 — Нова гра   2 — Правила   0 — Вихід: ");
                switch (choice) {
                    case 1: play(); break;
                    case 2: rules(); break;
                    case 0: System.out.println("До зустрічі!"); return;
                    default: throw new GameError("Оберіть пункт 0, 1 або 2.");
                }
            } catch (GameError e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }

    private static void rules() {
        System.out.println("Першим ходить X. По черзі обирайте вільні клітинки від 1 до 9.");
        System.out.println("Три однакові знаки в ряд, у стовпчик або по діагоналі дають перемогу.");
        System.out.println("Якщо поле заповнене й переможця немає, це нічия.");
    }

    private static void play() throws IOException {
        Game game = new Game();
        System.out.println("Введіть номер клітинки (1–9) або 0 для повернення в меню.");
        game.printBoard();
        while (!game.finished()) {
            try {
                int cell = readNumber("Хід " + game.currentPlayer() + ": ");
                if (cell == 0) {
                    System.out.println("Партію перервано.");
                    return;
                }
                game.move(cell);
                game.printBoard();
            } catch (GameError e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
        if (game.won()) {
            System.out.println("Переміг гравець " + game.currentPlayer() + "!");
        } else {
            System.out.println("Нічия!");
        }
    }
}
