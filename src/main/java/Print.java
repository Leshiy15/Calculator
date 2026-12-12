public class Print {

//private String first_num;
//private String second_num;
    private static final String RAVNO = "=";
    static Launch launch = new Launch();
    static String first_num = launch.getNum_1();
    static String second_num = launch.getNum_2();
    static String operator = launch.getOperator();


public static String vivod(){

    Double d = Calculator.calculate(first_num,second_num,operator);

    return String.format("%s %s %s %s %f",first_num,operator,second_num,RAVNO,d);
}


}

