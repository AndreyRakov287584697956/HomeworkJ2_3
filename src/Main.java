import java.util.*;
class NegativeNumberException extends Exception{
    public NegativeNumberException(String message) {
        super(message);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("Введите число, на которое вы хотите разделить 100: ");
                int userNumber = scanner.nextInt();
                if (userNumber > 0) {
                    int result = 100 / userNumber;
                    System.out.println("Результат: " + result);
                    break;
                } else {
                    throw new NegativeNumberException("Ошибка: введено отрицательное число! Попробуйте снова. ");
                }
            } catch (ArithmeticException e) {
                System.out.print("Ошибка: на ноль делить нельзя! Попробуйте снова. ");

            } catch (InputMismatchException e) {
                System.out.println("Ошибка: введено нечисловое значение! Попробуйте снова. ");
                scanner.next();
            } catch (NegativeNumberException e) {
                System.out.println(e.getMessage());
            }
        }
        scanner.close();
    }
}