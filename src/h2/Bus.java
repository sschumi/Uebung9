package h2;
import java.util.ArrayList;

public class Bus {
    ArrayList<Passenger> passengers;

    public Bus(){
        passengers = new ArrayList<>();
    }

    public void enterBus(Passenger p){
        passengers.add(p);
    }

    private void exitBus(){
        for(int i=0; i < passengers.size(); i++){
            if(passengers.get(i).visited == passengers.get(i).planned){
                passengers.remove(i);
            }
        }
    }

    public void nextStop(Passenger[] boarding){
        for(int i=0; i < passengers.size(); i++){
            passengers.get(i).visited += 1;
        }
        exitBus();
        for(int j=0; j < boarding.length; j++){
            passengers.add(boarding[j]);
        }
    }

    public void nextStop(){
        for(int i=0; i < passengers.size(); i++){
            passengers.get(i).visited += 1;
        }
        exitBus();
    }
}
