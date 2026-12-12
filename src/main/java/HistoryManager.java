import java.util.ArrayList;
import java.util.List;

public class HistoryManager {
    List<String> history = new ArrayList<>();
    final int MAX_SIZE = 10;

    public void addInHistory(String operation){
        history.add(operation);
        if (history.size() > MAX_SIZE){
            history.remove(0);
        }
    }
    public void clearHistory(){
        history.clear();
        System.out.println("История очищена");
    }

    public void last(){
        if (history.size() > 0){
            Print print = new Print();
            String[] word =  history.get(history.size()-1).split(" ");
            print.vivod(word[0],word[2],word[1]);
        }
        else{
            throw new EmptyHistoryException("В истории нету операций");
        }
    }

}
