import java.util.Locale;
import java.util.Scanner;
import entities.People;

public class Main {
    public static void main(String[] args) {
        String name = "", email = "";
        int room = 0;

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("How many rooms will be rented? ");
        int howMany = sc.nextInt();
        People[] rentedRooms = new People[10];

        for (int i = 0; i < howMany; i++) {
            System.out.println("Rent #" + (i + 1) + ":");

            System.out.print("Name: ");
            sc.nextLine();
            name = sc.nextLine();

            System.out.print("E-mail: ");
            email = sc.next();

            System.out.print("Room: ");
            room = sc.nextInt();

            if (room > 10 || room < 1) {
                System.out.println("Type just numbers between 1 and 10!\n");
                i--;
                continue;
            }

            if (rentedRooms[room] != null) {
                System.out.println("Room already taken! Choose another.\n");
                i--;
                continue;
            }

            rentedRooms[room] = new People(name, email, room);
            System.out.println();
        }

        busyRooms(rentedRooms);
        sc.close();
    }

    private static void busyRooms(People[] vector) {

        IO.print("Busy rooms: \n");

        for (int i=1; i<vector.length; i++) {
            if (vector[i] != null) {
                IO.print(i + ": " + vector[i].getName() + ", " + vector[i].getEmail() + "\n");
            }
        }
    }
}