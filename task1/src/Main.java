import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Введите первое число: ");
        double a = new Scanner(System.in).nextInt();
        System.out.println("Введите второе число: ");
        double b = new Scanner(System.in).nextInt();
        if (a < b){
            System.out.println("a < b");
        }else if (a > b){
            System.out.println("a > b");
        }else System.out.println("a = b");
        System.out.println("Сумма: " + (a + b));
        System.out.println("Разность: " + (a - b));
        System.out.println("Деление: " + (a / b));
        System.out.println("Умножение: " + (a * b));
    }
}
