// public class BusTicketingSystem {

//     // Bus Class
//     class Bus{
//         public int unique_ID;
//         public String route;
//         public int capacity;
//         public String Departure_Time;

//         // Constructor
//         public Bus(int unique_ID, String route , int capacity, String Departure_Time){
//             this.unique_ID = unique_ID;
//             this.route = route;
//             this.capacity = capacity;
//             this.Departure_Time = Departure_Time;
//         }
//         public void GetRoute(String route){
//             System.out.println("Bus Route:"+ route);
//         }
//         public void DepartureTime(String Departure_Time){
//             System.out.println("Bus Departure time:"+ Departure_Time);
//         }
//         public boolean checkAvailability(int seatsrequested){
//             if(seatsrequested <= capacity && seatsrequested>0 ){
//                 System.out.println("You requested for"+ seatsrequested+ " which are available on bus No"+ unique_ID);
//                 return true;
//             }else{
//                 System.out.println("Seats are not available on bus:"+ unique_ID);
//                 return false;
//             }
//         }
//     }

//     // Passenger Class
//     class Passenger{
//         public String name;
//         public String Contact_Details;
//         public int Passenger_ID;
    
    
//     // Constructor
//     public Passenger(String name, String Contact_Details, int Passenger_ID){
//         this.name = name;
//         this.Contact_Details = Contact_Details;
//         this.Passenger_ID = Passenger_ID;
//         }
//     }

//     // Ticket Class
//     class Ticket{
//         public Passenger passenger;
//         public Bus bus;
//         public String Departure_Point;
//         public String Arrival_Point;
//         public String date;
//         public String time;
    

//     // Constrcutor
//     public Ticket(Passenger passenger, Bus bus, String Departure_Point, String Arrival_Point, String date, String time){
//         this.passenger = passenger;
//         this.bus = bus;
//         this.Departure_Point  = Departure_Point;
//         this.Arrival_Point = Arrival_Point;
//         this.date = date;
//         this.time = time;
//         }
//    }

// //  Ticketing Counter
//     class Tickting_Counter{
//         public Ticket bookTicket(Passenger passenger, Bus bus, String Departure_Point, String Arrival_Point, String date, String time ){
//             System.out.println("-------Booking Ticket for:"+ passenger.name+"------");
            
//             Ticket ticket = new Ticket(passenger, bus, Departure_Point, Arrival_Point, date, time);

//             System.out.println("Ticket booked Successfully!");
//             return ticket;

//         }
//         public void CancelTicket(Ticket ticket){
//             System.out.println("Ticket for:"+ ticket.passenger.name+" has been Canceled.");
//         }
//     }  

//     // Admin Functionality class
//     class AdminFunctionality{
//         public void NewBus(String busNumber, String route){
//             System.out.println("New Bus Added");
//             System.out.println("Bus No:"+ busNumber+ " | Route:"+ route);
//         }
//         public void UpdateDetail(Bus bus, String route , int capacity , String Departure_Time ){
//             bus.route = route;
//             bus.Departure_Time = Departure_Time;
//             bus.capacity = capacity;
//             System.out.println("Bus Detail updated successfully for Bus no:"+ bus.unique_ID);
//         }
//         public void Manage_Passenger_Information(Passenger passenger, String name, String Contact_Details){
//             passenger.name = name;
//             passenger.Contact_Details = Contact_Details;
//             System.out.println("Passenger details updated Successfully for passenger no:"+ passenger.Passenger_ID);

//         }
//     }
//     public static void main(String[] args) {
//         Bus b1 = new Bus(12, "Lahore To Islamabad", 150, "9:00 AM To 5:00 PM");
//         b1.DepartureTime();

        

//     }
// }
