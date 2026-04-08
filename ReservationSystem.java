import java.util.*;

class Train {
    int trainId;
    String trainName;
    String source;
    String destination;
    int totalSeats;
    int availableSeats;

    static int idCounter = 1;

    Train(String name, String source, String destination, int seats) {
        this.trainId = idCounter++;
        this.trainName = name;
        this.source = source;
        this.destination = destination;
        this.totalSeats = seats;
        this.availableSeats = seats;
    }
}

class Ticket {
    int ticketId;
    Train train;
    String passengerName;
    int seatsBooked;

    static int idCounter = 1001;

    Ticket(Train train, String name, int seats) {
        this.ticketId = idCounter++;
        this.train = train;
        this.passengerName = name;
        this.seatsBooked = seats;
    }
}

public class ReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Train> trains = new ArrayList<>();
        List<Ticket> tickets = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n===== Railway Reservation System =====");
            System.out.println("1. Add Train");
            System.out.println("2. View Trains");
            System.out.println("3. Book Ticket");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. View Bookings");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                // ✅ Add Train
                case 1:
                    sc.nextLine();

                    System.out.print("Enter Train Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Source: ");
                    String src = sc.nextLine();

                    System.out.print("Enter Destination: ");
                    String dst = sc.nextLine();

                    System.out.print("Enter Total Seats: ");
                    int seats = sc.nextInt();

                    trains.add(new Train(name, src, dst, seats));

                    System.out.println("Train Added Successfully!");
                    break;

                // ✅ View Trains
                case 2:
                    System.out.println("\n--- Trains List ---");

                    for (Train t : trains) {
                        System.out.println("Train ID: " + t.trainId +
                                " | Name: " + t.trainName +
                                " | " + t.source + " -> " + t.destination +
                                " | Seats: " + t.availableSeats + "/" + t.totalSeats);
                    }
                    break;

                // ✅ Book Ticket
                case 3:
                    System.out.print("Enter Train ID: ");
                    int id = sc.nextInt();

                    Train selected = null;

                    for (Train t : trains) {
                        if (t.trainId == id) {
                            selected = t;
                            break;
                        }
                    }

                    if (selected == null) {
                        System.out.println("Train Not Found.");
                        break;
                    }

                    sc.nextLine();

                    System.out.print("Enter Passenger Name: ");
                    String pname = sc.nextLine();

                    System.out.print("Enter seats to book: ");
                    int bookSeats = sc.nextInt();

                    if (selected.availableSeats >= bookSeats) {
                        selected.availableSeats -= bookSeats;

                        tickets.add(new Ticket(selected, pname, bookSeats));

                        System.out.println("Seats Booked Successfully!");
                    } else {
                        System.out.println("No available seats!");
                    }
                    break;

                // ✅ Cancel Ticket
                case 4:
                    System.out.print("Enter Ticket ID: ");
                    int tid = sc.nextInt();

                    boolean found = false;
                    for (int i = 0; i < tickets.size(); i++) {
                        if (tickets.get(i).ticketId == tid) {
                            tickets.get(i).train.availableSeats += tickets.get(i).seatsBooked;
                            tickets.remove(i);
                            System.out.println("Ticket cancelled.");
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Ticket ID not found.");
                    }
                    break;

                // ✅ View Bookings
                case 5:
                    System.out.println("\n--- View Bookings ---");

                    for (Ticket t : tickets) {
                        System.out.println("Ticket ID: " + t.ticketId +
                                " | Passenger: " + t.passengerName +
                                " | Train: " + t.train.trainName +
                                " | Seats: " + t.seatsBooked);
                    }
                    break;

                // ✅ Exit
                case 6:
                    System.out.println("Exiting......");
                    break;

                default:
                    System.out.println("Invalid User Input.");
            }

        } while (choice != 6);
    }
}