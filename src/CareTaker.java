import java.util.ArrayList;
import java.util.List;

public class CareTaker {
    Symulacja originator;
    List<Memento> mementos = new ArrayList<>();

    CareTaker(Symulacja originator) {
        this.originator = originator;
    }

    public void create(){
        mementos.add(originator.memento());
    }

    public void restore(int number){
        originator.restore(mementos.get(number));
    }
}
