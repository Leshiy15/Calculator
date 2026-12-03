import java.util.Scanner;

public class Launch {


    public static void launch() {
        Scanner scanner = new Scanner(System.in);
        String word = "";
        Calculator calculator = new Calculator();
        while (true) {
            word = scanner.nextLine();
            if (word.equals("exit")) {
                break;
            }

            String[] example = word.split(" ");


            String num_1 = example[0].trim();
            String num_2 = example[1].trim();
            String operator = example[2].trim();
            try {
                calculator.calculate(num_1, num_2, operator);
            }catch (ArithmeticException e){
                System.out.println("На ноль делить нельзя");
            }catch (IllegalArgumentException e){
                System.out.println("Неккоретный ввод данных");
            }

        }
    }
}
