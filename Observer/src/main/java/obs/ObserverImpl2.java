package obs;

import java.util.ArrayList;
import java.util.List;

public class ObserverImpl2 implements Observer {
    private List<Integer> history = new ArrayList<Integer>();

    @Override
    public void update(Observable o) {
        if(o instanceof ObservableImpl obs){
            if(history.size() < 100){
                history.add(obs.getState());
                double sum = 0;
                for(int i = 0; i < history.size(); i++){
                    sum += history.get(i);
                }
                System.out.println("================== Observer Impl 2 ==================");
                System.out.println("Moyenne = " + sum/history.size());
                System.out.println("================== Observer Impl 2 ==================");
            }
        }
    }
}
