//Write a program thatwould input 10 numbers and then output the
//highest number. Output the lowest number as well.


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class loopingactivity1bufferedreader {
    public static void main(String[] args) throws IOException {

        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));


        int highest= 0;
        int lowest= 0;
        System.out.println("input 10 numbers: ");

        for(int i= 1;i<=10;i++){
            System.out.print("Number "+ i+ ": ");
            int num= Integer.parseInt(br.readLine());

            if (i == 1) {
                highest=num;
                lowest=num;
            }
            if (num > highest) {
                    highest = num;
            }

            if (num<lowest){
                lowest=num;
            }

        }
        System.out.println("\nHighest number: "+ highest);
        System.out.println("Lowest number: "+ lowest);

    }
}