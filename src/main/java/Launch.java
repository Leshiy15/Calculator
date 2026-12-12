import java.util.Scanner;

public class Launch {
    Scanner scanner = new Scanner(System.in);
    String word = scanner.nextLine();
    String[] example = word.split(" ");


    private String num_1 = example[0].trim();
    private String num_2 = example[1].trim();
    private String operator = example[2].trim();

    public String getNum_1() {
        return num_1;
    }

    public String getNum_2() {
        return num_2;
    }

    public String getOperator() {
        return operator;
    }

    public void launch() {

        String word = "";
        while (true) {

            if (word.equals("exit")) {
                break;
            } else if (word.equals("history")) {

            }else if (word.equals("last")) {

            }else if (word.equals("clear")) {

            }else if (word.equals("help")) {

            }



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
