package ru.mvawork.test.debezium;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;
import java.util.Scanner;

@SpringBootApplication
@Slf4j
public class Application implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("Приложение запущено");
        System.out.println("=== Приложение стартовало ===");
        System.out.println("Введите команды (help - показать помощь):");
        System.out.println("Для выхода введите 'exit' или 'quit'");
        System.out.println("----------------------------------------");

        Scanner scanner = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("> ");
                String input = scanner.nextLine().trim();

                if (input.isEmpty()) {
                    continue;
                }

                // Обработка команд
                processCommand(input);

                // Если пользователь хочет выйти
                if ("exit".equalsIgnoreCase(input) || "quit".equalsIgnoreCase(input)) {
                    log.info("Пользователь завершает приложение");
                    break;
                }

            } catch (Exception e) {
                log.error("Ошибка обработки команды: " + e.getMessage());
                System.out.println("Ошибка: " + e.getMessage());
            }
        }

        scanner.close();
        log.info("Приложение завершено");

    }
    private void processCommand(String command) {
        switch (command.toLowerCase()) {
            case "help":
                showHelp();
                break;
            case "status":
                System.out.println("Приложение работает нормально");
                break;
            case "clear":
                clearScreen();
                break;
            case "time":
                System.out.println("Текущее время: " + LocalDateTime.now());
                break;
            default:
                if (command.startsWith("echo ")) {
                    System.out.println(command.substring(5));
                } else {
                    System.out.println("Неизвестная команда: " + command);
                    System.out.println("Введите 'help' для списка команд");
                }
        }
    }

    private void showHelp() {
        System.out.println("\nДоступные команды:");
        System.out.println("  help     - Показать эту помощь");
        System.out.println("  status   - Проверить статус приложения");
        System.out.println("  time     - Показать текущее время");
        System.out.println("  echo [текст] - Вывести текст обратно");
        System.out.println("  clear    - Очистить экран");
        System.out.println("  exit/quit - Завершить приложение");
        System.out.println();
    }

    private void clearScreen() {
        try {
            if (System.getProperty("os.name").toLowerCase().contains("win")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    }
}
