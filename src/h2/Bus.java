package h2;
import java.util.ArrayList;

public class Bus {
    public ArrayList<Passenger> passengers;

    public Bus(){
        passengers = new ArrayList<>();
    }

    public void enterBus(Passenger p){
        passengers.add(p);
    }

    private void exitBus(){
        for(int i = passengers.size()-1; i >= 0; i--){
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

    public ArrayList<Passenger> findPassengersWithoutTickets(){
        ArrayList<Passenger> withoutTicket = new ArrayList<>();
        for(int i = passengers.size() - 1; i >=0; i--){
            if (passengers.get(i).ticket == false){
                withoutTicket.add(0, passengers.get(i));
                passengers.remove(i);
            }
        }
        return withoutTicket;
    }

    public void transferPassengers(Bus otherBus, String[] passengerNames){
        for(int i = passengers.size() - 1; i >= 0; i--){
            for(int j = 0; j < passengerNames.length; j++){
                if(passengers.get(i).name.equals(passengerNames[j])){
                    otherBus.enterBus(passengers.get(i));
                    passengers.remove(i);
                    break;
                }
            }
        }
    }
}
