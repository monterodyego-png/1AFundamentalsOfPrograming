import javax.swing.*;
import java.text.DecimalFormat;

/*3. Mucho Dinero has P20,000.00 in his savings account.
Write a program that would enter a series of numbers terminated
 by a 0 sentinel. A positive number would mean a deposit in his
 account and a negative number would mean a withdrawal.
 For each numbered entered the outstanding balance must be displayed.
  The program should also check whether the amount to be withdrawn has
  sufficient funds. If there is not, the message “INSUFFICIENT FUNDS!”
  must be displayed.

*/
public class loopingactivity3joptionpane {
    public static void main(String[] args){

        DecimalFormat dc = new DecimalFormat("0.00");

        double balance = 20000;
        double amount;

        amount = Double.parseDouble(JOptionPane.showInputDialog("Enter amount (0 to stop):"));

        while (amount != 0) {

            if (amount > 0) {
                balance += amount;
            }
            else if (amount < 0) {

                if (balance + amount >= 0) {
                    balance += amount;
                }
                else {
                    System.out.println("INSUFFICIENT FUNDS!");
                }
            }



            JOptionPane.showMessageDialog(null,"Outstanding Balance: " +dc.format(balance));

            amount = Double.parseDouble(JOptionPane.showInputDialog("Enter amount (0 to stop):"));
        }
        JOptionPane.showMessageDialog(null,"Transaction Ended!");
    }
}

