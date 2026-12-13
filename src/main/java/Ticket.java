import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Ticket {
    private String row;
    private int seat;
    private double price;
    private Person person;

    public Ticket(String row, int seat, double price, Person person) {
        this.row = row;
        this.seat = seat;
        this.price = price;
        this.person = person;
    }

    public String getRow() {
        return row;
    }

    public int getSeat() {
        return seat;
    }

    public double getPrice() {
        return price;
    }

    public Person getPerson() {
        return person;
    }

    public void setRow(String row) {
        this.row = row;
    }

    public void setSeat(int seat) {
        this.seat = seat;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public void printTicketInfo() {
        System.out.println("\nTicket Information:");
        System.out.println("Row: " + row);
        System.out.println("Seat: " + seat);
        System.out.println("Price: £" + price);
        if (person != null) {
            System.out.println("\nPersonal Information: ");
            person.printPersonInfo();
        }
        else {
            System.out.println("Sorry, No personal informations are available!");
        }
    }

    public void save() {
        String directory = "Ticket Information";
        String filename = Paths.get(directory, "Seat " + row + seat + ".txt").toString();
        try {
            Files.createDirectories(Paths.get(directory));
        } catch (IOException e) {
            System.err.println("Error creating ticket information directory: " + e.getMessage());
            return;
        }

        try (FileWriter writer = new FileWriter(filename)) {

            writer.write("Row: " + row + "\n");
            writer.write("Seat: " + seat + "\n");
            writer.write("Price: £" + price + "\n");
            if (person != null) {
                writer.write("\nPersonal Information: \n");
                writer.write("Name: " + person.getName() + "\n");
                writer.write("Surname: " + person.getSurname() + "\n");
                writer.write("Email: " + person.getEmail() + "\n");
            } else {
                writer.write("Sorry, No personal information available!\n");
            }
        } catch (IOException e) {
            System.err.println("Error writing ticket information to file: " + e.getMessage());
        }
    }
}
