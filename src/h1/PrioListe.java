package h1;
import java.util.ArrayList;

public class PrioListe {
    ArrayList<Patient> myList = new ArrayList<> ();

    public void addPatient(Patient p){
        if (myList.isEmpty()){
            myList.add(p);
        } else {
            for (int i = 0; i < myList.size(); i++) {
                if (myList.get(i).prio > p.prio) {
                    myList.add(i, p);
                }
            }
        }
    }

    public Patient getNextPatient(){
        Patient p = myList.get(0);
        myList.remove(0);
        return p;
    }

    public int getPosition(Patient p){
        return myList.indexOf(p);
    }

}
