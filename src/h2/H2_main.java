package h2;

public class H2_main {
    public static void main(String[] args){
        Bus a = new Bus();
        a.enterBus(new Passenger("Anna", 2,true));
        a.enterBus(new Passenger("Ben", 2, true));
        a.enterBus(new Passenger("Clara", 2, true));
    }
}
