import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner inputStream = new Scanner(System.in);
        System.out.println("Последовательно введите два целых числа:");
        int variable1 = inputStream.nextInt();
        int variable2 = inputStream.nextInt();
        inputStream.nextLine();

        System.out.println("Введите математическую операцию (доступные операции +,-,*,/):");
        String mathOperation = inputStream.nextLine();

        switch (mathOperation){
            case "+":
                System.out.println(variable1 + variable2);
                break;
            case "-":
                System.out.println(variable1 - variable2);
                break;
            case "*":
                System.out.println(variable1 * variable2);
                break;
            case "/":
                System.out.println(variable1 / (double)variable2);
                break;
            default:
                System.out.println("Я не знаю такой операции.");
        }
    }
}