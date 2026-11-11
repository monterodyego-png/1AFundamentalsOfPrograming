/*You need to track the average temperature for five days.

Task: Write a Java program that accomplishes the following:

Declare and instantiate a 1D double array named temperatures that can hold exactly 5 elements.

Assign the following values to the array using their specific indexes: 32.5, 34.0, 31.8, 33.2, and 35.1.

Use a standard for loop and the .length property to print each temperature to the console.

Update the temperature for the third day (index 2) from 31.8 to 32.0.

Print the updated temperature for the third day to the console.*/


public class DailyTemperatureTracker {      //class declared
    public static void main(String[] args){     // Main method kung saan magsisimula ang programa ng pang araw-araw ng pagsubaybay ng temperatura.

        double[] temperatures = new double[5];// paggawa ng dobleng array na kayang magimbak ng limang halaga

        temperatures[0]=32.5;//pagtalaga ng halagang 32.5 na temperatura sa ikaunang araw.(tinatawag din na index 0)
        temperatures[1]=34.0;//pagtalaga ng halagang 34.0 na temperatura sa ikaunang araw.(tinatawag din na index 1)
        temperatures[2]=31.8;//pagtalaga ng halagang 31.8 na temperatura sa ikaunang araw.(tinatawag din na index 2)
        temperatures[3]=33.2;//pagtalaga ng halagang 33.2 na temperatura sa ikaunang araw.(tinatawag din na index 3)
        temperatures[4]=35.1;//pagtalaga ng halagang 35.1 na temperatura sa ikaunang araw.(tinatawag din na index 4)

        System.out.println("Daily Temperature: ");//pag limbag ng pamagat o titulo

        for (int i = 0; i< temperatures.length;i++){ // sa pamimigitan ng .length ay mag lolooping ito sa lahat ng limang elemento.
            System.out.println("Day "+ (i+1)+ ": "+ temperatures[i]);// ito ay nagpapakita ng temperatura sa bawat araw.
        }// sinarado ang paguulit-ulit

        temperatures[2]=32.0;// pagbabago ng temperatura ng pangatlong araw mula sa 31.8 upang maging 32.0

        System.out.println("Day 3 updated Temperature: "+ temperatures[2]);  //pagpapahayag na bagong temperatura ng ikatlong araw.
    }// pagsasara ng pangunahing pamaraan
}// pagsara ng pampublikong klase