public class Calculator {



    public static int calculate(String a,String b,String operator){
        int first_num;
        int second_num;
        try{
            first_num = Integer.parseInt(a.trim());
            second_num = Integer.parseInt(b.trim());

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Неккоректый ввод данных");

        }


        switch (operator){
            case "+":
                System.out.printf("%d %s %d = %d", first_num, operator, second_num, first_num + second_num);
                System.out.println();
                break;

            case "-":

                System.out.printf("%d %s %d = %d", first_num, operator, second_num, first_num - second_num);
                System.out.println();
                break;

            case "*":

                System.out.printf("%d %s %d = %d", first_num, operator, second_num, first_num * second_num);
                System.out.println();
                break;

            case "/":
                try {
                    System.out.printf("%d %s %d = %d", first_num, operator, second_num, first_num / second_num);
                    System.out.println();
                    break;
                }catch (ArithmeticException e) {
                    throw new ArithmeticException ("Нельзя делить на ноль");

                }

            default: throw new IllegalArgumentException("Неизвестный оператор " + operator);
        }



    }
}
