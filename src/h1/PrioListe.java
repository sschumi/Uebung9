package h1;
import java.util.ArrayList;

public class PrioListe {
    public ArrayList<Patient> myList = new ArrayList<> ();

    public void addPatient(Patient p){
        if (myList.isEmpty()){
            myList.add(p);
        } else {
                int i = 0;
                while(i < myList.size() && myList.get(i).prio < p.prio){
                    i++;
                }
                myList.add(i, p);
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
