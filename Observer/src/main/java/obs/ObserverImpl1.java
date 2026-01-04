package obs;

public class ObserverImpl1 implements Observer {
    @Override
    public void update(Observable o) {
        if(o instanceof ObservableImpl obs){
            System.out.println("================== Observer Impl 1 ==================");
            System.out.println("New State = " + obs.getState());
            System.out.println("================== Observer Impl 1 ==================");
        }
    }
}
