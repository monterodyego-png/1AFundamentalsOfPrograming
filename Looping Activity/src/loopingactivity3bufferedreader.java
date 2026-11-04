import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.DecimalFormat;

public class loopingactivity3bufferedreader {
    public static void main(String[] args) throws IOException {

        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        DecimalFormat dc= new DecimalFormat("0.00");
/*3. Mucho Dinero has P20,000.00 in his savings account.
Write a program that would enter a series of numbers terminated
 by a 0 sentinel. A positive number would mean a deposit in his
 account and a negative number would mean a withdrawal.
 For each numbered entered the outstanding balance must be displayed.
  The program should also check whether the amount to be withdrawn has
  sufficient funds. If there is not, the message “INSUFFICIENT FUNDS!”
  must be displayed.*/
        double balance = 20000;
        double amount;
        System.out.print("Enter amount (0 to stop):");
        amount = Double.parseDouble(br.readLine());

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

            System.out.println("Outstanding Balance: " +dc.format(balance));

            amount = Double.parseDouble(br.readLine());
        }
    }
}
