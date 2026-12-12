import java.util.ArrayList;
import java.util.List;

public class HistoryManager {
    List<String> operation_history = new ArrayList<>();
    final int MAX_SIZE = 10;
    Calculator calculator = new Calculator();

    public void addInHistory(String operation){
        operation_history.add(operation);
        if (operation_history.size() > MAX_SIZE){
            operation_history.remove(0);
        }
    }
    public void clearHistory(){
        operation_history.clear();
        System.out.println("История очищена");
    }

    public void last(){
        if (operation_history.size() > 0){
            String[] word =  operation_history.get(operation_history.size()-1).split(" ");

        }
        else{
            throw new EmptyHistoryException("В истории нету операций");
        }
    }


    public void history(){
        for (int i = 0; i < operation_history.size(); i++) {
            System.out.print(i+1 + ")");

        }
    }

}
