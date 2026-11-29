import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        String word = "";
        while (true){
            word = scanner.nextLine();
            if (word.equals("exit")){
                break;
            }
            calculate(word.split(" ")[0],word.split(" ")[1],word.split(" ")[2]);


        }

    }

    public static void calculate(String a,String b,String operator){
        try{
            int a_int = Integer.parseInt(a);
            int b_int = Integer.parseInt(b);

        } catch (Exception e) {
            System.out.println("Неккоректный ввод данных");
            return;

        }
        int a_int = Integer.parseInt(a);
        int b_int = Integer.parseInt(b);
        switch (operator){
            case "+":



                    System.out.printf("%d %s %d = %d", a_int, operator, b_int, a_int + b_int);
                    System.out.println();
                    break;

            case "-":

                    System.out.printf("%d %s %d = %d", a_int, operator, b_int, a_int - b_int);
                    System.out.println();
                    break;

            case "*":

                    System.out.printf("%d %s %d = %d", a_int, operator, b_int, a_int * b_int);
                    System.out.println();
                    break;

            case "/":
                try {
                    System.out.printf("%d %s %d = %d", a_int, operator, b_int, a_int / b_int);
                    System.out.println();
                    break;
                }catch (ArithmeticException e) {
                    System.out.println("Нельзя делить на ноль");
                    break;
                }


        }


    }
}
