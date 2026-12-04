package BusReservation;

public class Bus {
    private int BusNo;
    private boolean AC;
    private int capacity;

    Bus(int no,boolean ac,int cap){
        this.BusNo=no;
        this.AC=ac;
        this.capacity=cap;
    }
    public int getBusNo(){
        return BusNo;
    }
    public boolean isAC(){
        return AC;
    }
    public int getcapacity(){
        return capacity;
    }
    public void setAC(boolean val){
        AC=val;
    }

    public void setcapacity(int cap){
        capacity=cap;
    }
    public void displayBusInfo(){
        System.out.println("BusNo: "+BusNo+" AC: "+AC+" Capacity: "+capacity);
    }
}
