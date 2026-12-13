import java.util.InputMismatchException;
import java.util.Scanner;

public class PlaneManagement {

    private static final String seats[][] = {new String[14], new String[12], new String[12], new String[14]};
    private static final Ticket[] soldTicket = new Ticket[52];

    private static int i = 0;

    public static void main(String[] args) {
        Scanner selectOption = new Scanner(System.in);
        while (true) {
            System.out.println("********************************************");
            System.out.println("*               MENU OPTIONS               *");
            System.out.println("********************************************");
            System.out.println();
            System.out.println("1) Buy a seat");
            System.out.println("2) Cancel a seat");
            System.out.println("3) Find first available seat");
            System.out.println("4) Show seating plan");
            System.out.println("5) Print tickets information and total sales");
            System.out.println("6) Search tickets");
            System.out.println("0) Quit");
            System.out.println("********************************************");
            System.out.print("Please select an option: ");

            try {
                int choice = selectOption.nextInt();
                switch (choice) {
                    case 1:
                        buy_seat();
                        break;

                    case 2:
                        cancel_seat();
                        break;

                    case 3:
                        find_first_available();
                        break;

                    case 4:
                        show_seating_plan();
                        break;

                    case 5:
                        print_ticket_info();
                        break;

                    case 6:
                        search_ticket();
                        break;

                    case 0:
                        System.out.println("Exiting...\u263A");
                        return;
                    default:
                        System.out.println("Invalid Choice!!!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid choice!!!");
                selectOption.next();
            }
        }
    }

    private static void buy_seat () {
        Scanner buySeat = new Scanner(System.in);

        System.out.print("Enter a row letter (A,B,C,D): ");
        String rowLetter = buySeat.next().toUpperCase();

        if (!rowLetter.matches("[A-D]")) {
            System.out.println("Invalid row letter!!!");
            return;
        }
        System.out.print("Enter a seat number: ");
        int seatNumber;

        try {
            seatNumber = buySeat.nextInt();

            if (seatNumber < 1 || seatNumber > 14) {
                System.out.println("Invalid seat Number!!!");
                return;
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid seat Number!!!");
            buySeat.next();
            return;
        }

        buySeat.nextLine();
        if (seats[rowLetter.charAt(0) - 'A'][seatNumber - 1] == null) {
            System.out.print("Enter your first name: ");
            String name = buySeat.nextLine();
            System.out.print("Enter your surname: ");
            String surname = buySeat.nextLine();
            System.out.print("Enter your e-mail address: ");
            String email = buySeat.nextLine();

            Person person = new Person(name, surname, email);
            double price = calculatePrice(seatNumber);

            Ticket ticket = new Ticket(rowLetter, seatNumber, price, person);
            ticket.save();
            int index = 0;
            while (index < soldTicket.length && soldTicket[index] != null) {
                index++;
            }

            if (index < soldTicket.length) {
                soldTicket[index] = ticket;
            } else {
                System.out.println("No more tickets can be sold!");
                return;
            }

            switch (rowLetter) {
                case "A":
                    seats[0][seatNumber - 1] = "X";
                    System.out.println("You're seat is " + rowLetter + seatNumber);
                    System.out.println("Thank you!!!");
                    break;

                case "B":
                    seats[1][seatNumber - 1] = "X";
                    System.out.println("You're seat is " + rowLetter + seatNumber);
                    System.out.println("Thank you!!!");
                    break;

                case "C":
                    seats[2][seatNumber - 1] = "X";
                    System.out.println("You're seat is " + rowLetter + seatNumber);
                    System.out.println("Thank you!!!");
                    break;

                case "D":
                    seats[3][seatNumber - 1] = "X";
                    System.out.println("You're seat is " + rowLetter + seatNumber);
                    System.out.println("Thank you!!!");
                    break;
            }
        } else {
            System.out.println("Sorry, Seat is not available!!!");
        }
    }

    private static void cancel_seat () {
        Scanner cancelSeat = new Scanner(System.in);

        System.out.print("Enter a row letter (A,B,C,D): ");
        String rowLetter = cancelSeat.next().toUpperCase();

        if (!rowLetter.matches("[A-D]")) {
            System.out.println("Invalid row letter!!!");
            return;
        }
        System.out.print("Enter a seat number: ");
        int seatNumber;

        try {
            seatNumber = cancelSeat.nextInt();

            if (seatNumber < 1 || seatNumber > 14) {
                System.out.println("Invalid seat Number!!!");
                return;
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid seat Number!!!");
            cancelSeat.next();
            return;
        }

        switch (rowLetter) {
            case "A":
                if ("X".equals(seats[0][seatNumber - 1])) {
                    seats[0][seatNumber - 1] = "O";
                    System.out.println("You're seat " + rowLetter + seatNumber + " cancelled!");
                }else {
                    System.out.println("This seat is not booked!");
                }
                break;

            case "B":
                if ("X".equals(seats[1][seatNumber - 1])) {
                    seats[1][seatNumber - 1] = "O";
                    System.out.println("You're seat " + rowLetter + seatNumber + " cancelled!");
                }else {
                    System.out.println("This seat is not booked!");
                }
                break;

            case "C":
                if ("X".equals(seats[2][seatNumber - 1])) {
                    seats[2][seatNumber - 1] = "O";
                    System.out.println("You're seat " + rowLetter + seatNumber + " cancelled!");
                }else {
                    System.out.println("This seat is not booked!");
                }
                break;

            case "D":
                if ("X".equals(seats[3][seatNumber - 1])) {
                    seats[3][seatNumber - 1] = "O";
                    System.out.println("You're seat " + rowLetter + seatNumber + " cancelled!");
                }else {
                    System.out.println("This seat is not booked!");
                }
                break;
        }
    }

    private static void find_first_available(){
        boolean find = false;

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == null) {
                    char rowLetter = (char) ('A' + i);
                    System.out.println("First available seat: " + rowLetter + (j + 1));
                    find = true;
                    break;
                }
            }
            if (find) {
                break;
            }
        }
        if (!find) {
            System.out.println("Sorry, No available seats.");
        }
    }

    private static void show_seating_plan() {
        System.out.println("*     SEATING PLAN     *");
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == null) {
                    System.out.print("O");
                }
                else {
                    System.out.print(seats[i][j]);
                }
            }
            System.out.println();
        }
    }

    private static void print_ticket_info() {
        System.out.println("*     TICKET INFORMATION     *");
        double totalSales = 0.0;

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if ("X".equals(seats[i][j])) {
                    char rowLetter = (char) ('A' + i);
                    int seatNumber = j + 1;

                    Ticket ticket = soldTicket[j];

                    System.out.println("Seat: " + rowLetter + seatNumber);
                    System.out.println("Price: £" + ticket.getPrice());
                    ticket.printTicketInfo();

                    totalSales += ticket.getPrice();
                    System.out.println();
                }
            }
        }
        System.out.println("Total sales: £" + totalSales);
    }

    private static double calculatePrice (int seatNumber){
        if (seatNumber >= 1 && seatNumber <= 5) {
            return 200.0;
        } else if (seatNumber >= 6 && seatNumber <= 9) {
            return 150.0;
        } else {
            return 180.0;
        }
    }

    private static void search_ticket () {
        Scanner searchTicket = new Scanner(System.in);

        System.out.print("Enter a row letter (A,B,C,D): ");
        String rowLetter = searchTicket.next().toUpperCase();

        System.out.print("Enter a seat number: ");
        int seatNumber = searchTicket.nextInt();

        for (int i = 0; i < soldTicket.length; i++) {
            Ticket ticket = soldTicket[i];

            if (ticket != null && ticket.getRow().equals(rowLetter) && ticket.getSeat() == seatNumber) {
                ticket.printTicketInfo();
                return;
            }
        }
        System.out.println("This seat is available!");
    }
}