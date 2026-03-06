package vn.edu.giadinh.presentation;

import java.util.ArrayList;
import java.util.List;

public class Publisher {
    private List<Subscriber> listSub = new ArrayList<>();

    public void registerSubscriber(Subscriber subscriber) {
        listSub.add(subscriber);
    }

    public void removeSubscriber(Subscriber subscriber) {
        listSub.remove(subscriber);
    }

    public void notifySubscribers() {
        for(Subscriber subscriber : listSub) {
            subscriber.update();
        }
    }
}
