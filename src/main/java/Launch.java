import java.util.Scanner;

public class Launch {

    public static void launch() {
        Scanner scanner = new Scanner(System.in);
        String word = "";
        while (true) {
            word = scanner.nextLine();
            if (word.equals("exit")) {
                break;
            } else if (word.equals("history")) {

            }else if (word.equals("last")) {

            }else if (word.equals("clear")) {

            }else if (word.equals("help")) {

            }

            String[] example = word.split(" ");


            String num_1 = example[0].trim();
            String num_2 = example[1].trim();
            String operator = example[2].trim();
            try {
                Print.vivod(num_1,num_2,operator);
            }catch (ArithmeticException e){
                System.out.println("На ноль делить нельзя");
            }catch (Exception e){
                System.out.println("Неккоретный ввод данных");
            }

        }
    }
}
