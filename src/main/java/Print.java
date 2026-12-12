public class Print {

//private String first_num;
//private String second_num;
    private static final String RAVNO = "=";

public static void vivod(String first_num,String second_num,String c){

    System.out.printf("%s %s %s %s %.1f",first_num,c,second_num,RAVNO,Calculator.calculate(first_num,second_num,c));
    System.out.println();
}


}

