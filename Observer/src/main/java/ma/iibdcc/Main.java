package ma.iibdcc;

import obs.*;

public class Main {
    public static void main(String[] args) {
        ObservableImpl observable = new ObservableImpl();
        Observer o1 = new ObserverImpl1();
        Observer o2 = new ObserverImpl2();
        observable.subscribe(o1);
        observable.subscribe(o2);
        observable.setState(10);
        observable.subscribe((obs) -> {
            if(obs instanceof ObservableImpl o) {
                System.out.println("================== Observer Impl 3 ==================");
                System.out.println("Res = "+ o.getState() * Math.cos(o.getState()));
                System.out.println("-----------------------------------------------------");
            }
        });
        observable.setState(90);
        observable.setState(70);
        observable.unsubscribe(o2);
        observable.setState(100);

    }
}