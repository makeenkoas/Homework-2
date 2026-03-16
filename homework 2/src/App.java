import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        String name, description;
        int prior;
        System.out.println("Привет! Я таск-трекер!!!");
        System.out.println("Напиши название задачи");
        name = scanner.nextLine();
        System.out.println("Напиши описание");
        description = scanner.nextLine();
        System.out.println("Напиши приоритет");
        prior = Integer.parseInt(scanner.nextLine()); 
        System.out.println("Вот данные:");
        System.out.println("Название: " + name);
        System.out.println("Приоритет: " + prior);
        System.out.println("Описание: " + description);        
    }
}
    