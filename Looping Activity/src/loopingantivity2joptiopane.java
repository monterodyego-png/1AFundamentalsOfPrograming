//2. Write an application that displays all even numbers
// from 2 to 100 inclusive, and that starts a new line after
// every multiple of 20 (20, 40, 60, and 80).

import javax.swing.JOptionPane;

public class loopingantivity2joptiopane {
    public static void main(String[] args) {

        String output= " ";
        for (int i = 2; i<=100; i+=2){
            output += i+ " ";
            if (i% 20== 0){
                output += "\n";
            }
        }

        JOptionPane.showMessageDialog(null,output);
    }
}