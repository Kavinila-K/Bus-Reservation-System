package BusReservation;
import java.text.ParseException;
import java.util.*;
import java.text.SimpleDateFormat;
public class BusProcess {
    public static void main(String args[]){
        ArrayList<Bus>buses=new ArrayList<Bus>();
        buses.add(new Bus(1,true,45));
        buses.add(new Bus(2,false,50));
        buses.add(new Bus(3,true,60));

        ArrayList<Booking>bookings=new ArrayList<Booking>();

        int UserOption=1;
        Scanner scanner=new Scanner(System.in);
        for(Bus b:buses){
            b.displayBusInfo();
        }

        while(UserOption!=4){
            System.out.println("1.Book 2.Cancel Booking 3.Check Remaining Seats 4.Exit");
            UserOption=scanner.nextInt();
            if(UserOption==1){
                Booking booking=new Booking();
                if(booking.isAvailable(bookings,buses)){
                    bookings.add(booking);
                    System.out.println("Your booking is confirmed");
                }
                else
                    System.out.println("Sorry,Bus is FULL.Try to book other bus or date");

            }
            if(UserOption==2){
                Scanner scan=new Scanner(System.in);
                System.out.println("Enter name: ");
                String PassengerName=scan.next();
                System.out.println("Enter BusNumber: ");
                int BusNo=scan.nextInt();
                Booking.cancel(bookings,PassengerName,BusNo);
            }
            if(UserOption==3){
                Date date=null;
                Scanner scanners=new Scanner(System.in);
                System.out.println("Enter BusNumber: ");
                int BusNo=scanners.nextInt();
                System.out.println("Enter date(dd-mm-yyyy): ");
                String dateInput=scanners.next();
                SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
                try {
                    date = dateFormat.parse(dateInput);
                } catch (ParseException e) {
                    e.printStackTrace();
                }
                System.out.println(Booking.CheckRemainingSeats(bookings,buses,BusNo,date));
            }
        }
    }
}
