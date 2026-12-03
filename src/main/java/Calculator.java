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
                return first_num + second_num;

            case "-":

                return first_num - second_num;

            case "*":

                return first_num * second_num;

            case "/":
                division(first_num,second_num);
                return first_num / second_num;

                }

            throw new IllegalArgumentException("Неизвестный оператор " + operator);
        }


        public static void division(int first,int second) {
            if (second == 0){
                throw new ArithmeticException("На ноль делить нельзя");
            }

            }



    }

