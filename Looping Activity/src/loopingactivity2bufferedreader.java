import java.io.BufferedReader;
import java.io.InputStreamReader;

public class loopingactivity2bufferedreader {
    public static void main(String[]args){
        //2. Write an application that displays all even numbers
        // from 2 to 100 inclusive, and that starts a new line after
        // every multiple of 20 (20, 40, 60, and 80).

        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        int i;
        for (i=2;i<=100;i+=2){
            System.out.print(i +" ");
            if (i%20==0){
                System.out.println();
            }
        }
        }

}
