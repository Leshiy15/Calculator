public class Calculator {



    public static double calculate(String a,String b,String operator){
        double first_num;
        double second_num;
        try{
            first_num = Double.parseDouble(a.trim());
            second_num = Double.parseDouble(b.trim());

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


        public static void division(double first,double second) {
            if (second == 0){
                throw new ArithmeticException("На ноль делить нельзя");
            }

            }



    }

