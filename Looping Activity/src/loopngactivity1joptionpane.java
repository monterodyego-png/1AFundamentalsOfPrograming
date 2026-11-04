import javax.swing.JOptionPane;

public class loopngactivity1joptionpane {
    public static void main(String[] args){


        int highest= 0;
        int lowest= 0;
        JOptionPane.showMessageDialog(null,"input 10 numbers: ");


        for(int i= 1;i<=10;i++){

            int num= Integer.parseInt(JOptionPane.showInputDialog("Number "+ i+ ": "));

            if (i == 1) {
                highest = num;
                lowest = num;
            }
            if (num> highest){
                highest=num;
            }

            if (num<lowest){
                lowest=num;
            }

        }
        JOptionPane.showMessageDialog(null,"Highest number: "+ highest + "\nLowest number: "+ lowest);


    }
}
