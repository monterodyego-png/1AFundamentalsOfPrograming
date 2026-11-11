/*Instructions
Add comment each line of code then explain in tagalog

A small private cinema has 2 rows with 3 seats each. You need to map out who is sitting where using a 2D array.

Task: Write a Java program that accomplishes the following:

Declare and initialize a 2D String array named seats using the following data:

Row 1: "Alice", "Bob", "Charlie"

Row 2: "David", "Emma", "Frank"

Access and print the name of the person sitting in the second row, third column (Frank) by using the correct row and column indices.

Replace "Bob" with "Vacant" in the array.

Import java.util.Arrays and use the Arrays.deepToString() method to print the entire seating arrangement in one line.
*/
import java.util.Arrays; // pagimport ng Arrays class upang magamit ang deepToString() na pamamaraan


public class CinemaSeatingChart { // Pagdedeklara ng  pampublikong class

    public static void main(String[] args) { // Main method kung saan magsisimula ang programa

        String[][] seats = { // Pagdedeklara at pag-initialize ng 2D String array
                {"Alice", "Bob", "Charlie"}, // Row 1 na may tatlong pangalan
                {"David", "Emma", "Frank"} // Row 2 na may tatlong pangalan
        }; // Pagsasara ng 2D array

        System.out.println("Person in Row 2, Column 3: " + seats[1][2]); // Pagpapakita ng pangalan sa ikalawang row at ikatlong column

        seats[0][1] = "Vacant"; // Pagpapalit ng pangalan ni Bob sa Vacant

        System.out.println("Updated Cinema Seating Chart: " + Arrays.deepToString(seats)); // Pagpapakita ng buong seating arrangement sa isang linya

    } // Pagsasara ng pangunahing pamamaraan
} // Pagsasara ng pampublikong klase