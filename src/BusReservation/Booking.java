package BusReservation;
import java.text.ParseException;
import java.util.Date;
import java.util.*;
import java.text.SimpleDateFormat;
public class Booking {
    String PassengerName;
    int BusNo;
    Date date;

    Booking() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name: ");
        PassengerName = scanner.next();
        System.out.println("Enter BusNumber: ");
        BusNo = scanner.nextInt();
        System.out.println("Enter date(dd-mm-yyyy): ");
        String dateInput = scanner.next();
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        try {
            date = dateFormat.parse(dateInput);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }
    public boolean isAvailable(ArrayList<Booking> bookings,ArrayList<Bus> buses){
        int capacity=0;
        for(Bus bus:buses){
            if(bus.getBusNo()==BusNo)
                capacity = bus.getcapacity();
        }
        int booked=0;
        for(Booking b:bookings){
            if(b.BusNo==BusNo && b.date.equals(date))
                booked++;
            }return booked<capacity?true:false;
    }
    public static void cancel(ArrayList<Booking>bookings,String PassengerName,int BusNo){
        for(Booking b:bookings){
            if(b.BusNo==BusNo && b.PassengerName.equalsIgnoreCase(PassengerName)){
                bookings.remove(b);
                System.out.println("Your booking is cancelled successfully");
                return;
            }
        }System.out.println("NO RECORD MATCHES");
    }
    public static int CheckRemainingSeats(ArrayList<Booking> bookings,ArrayList<Bus> buses,int BusNo,Date date){
        int capacity=0;
        int booked=0;
        for(Bus b:buses) {
            if (b.getBusNo() == BusNo) {
                capacity = b.getcapacity();
                for (Booking bk : bookings) {
                    if (bk.BusNo==BusNo  && bk.date.equals(date)) {
                        booked++;
                    }
                }
            }
        }return capacity-booked;
        }

        }
