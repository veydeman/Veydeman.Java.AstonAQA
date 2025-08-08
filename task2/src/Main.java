import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Введите первую строку: ");
        String a = new Scanner(System.in).nextLine();
        System.out.println("Введите вторую строку: ");
        String b = new Scanner(System.in).nextLine();
        if(a.equals(b)){
            System.out.println("Строки идентичны");
        }else System.out.println("Строки неидентичны");
    }
}
