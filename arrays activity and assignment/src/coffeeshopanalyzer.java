import java.text.DecimalFormat;

public class coffeeshopanalyzer { //javaclass
    public static void main(String[] args){//main method

        DecimalFormat dc= new DecimalFormat("0.00");//paglimita sa dalawang decimal places ng isang double variable
        int [] weeklySales={120,145,130,155,180,210,195};// nagdeklara at nagsimula ng integer array na nagngangalang weeklySales na may hawak na 7 halaga ng pinagbentahan sa kapehan.
        String[] daysOfWeek ={"Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"}; //sinulid arrays ng mga araw sa loobg ng isang linggo.

        for (int i=0;i<weeklySales.length;i++){     // ito ay ang paglimbag  ng pingabentahan sa bawat araw sa loob ng isang linggo ng paulit-ulit.
            System.out.println(daysOfWeek[i]+ " sales: "+ weeklySales[i]);
        }
        int totalSales=0;  // isang integer na tinawag na kabuohan ng pinagbentahan
        for (int dailySale: weeklySales){ //paggamit ng enhanced na loop para magtala ng kabuohan ng pinagbentahan
            totalSales+=dailySale;
        }

        double averageSales= (double) totalSales/weeklySales.length; // Paalala: pagamit ng totalsales sa double ay naiiwasan ang  integer division truncation.
        System.out.println("\n---Weekly Summary---");//paglimbag ng kabuohang benta sa loob ng isang linggo.
        System.out.println("Total Sales: "+ totalSales+ "cups");
        System.out.println("Average Daily Sales: "+ dc.format(averageSales)+ " cups");

        int maxSales= weeklySales[0];//paggawa ng interger variable na maxsales at ang initial value ay 1st elemento ng array( weeklysales[0])
        int minSales=weeklySales[0];//paggawa ng interger variable na minsales at ang initial value ay 1st elemento ng array( weeklysales[0])
        String bestDay=daysOfWeek[0];//string variable na bestday at initial value nito ay ang unang elmento sa daysofweek[o]
        String worstDay=daysOfWeek[0];//string variable na worstday at initial value nito ay ang unang elmento sa daysofweek[o]
        for (int i=0;i<weeklySales.length;i++){
            if (weeklySales[i]>maxSales){
                maxSales= weeklySales[i];bestDay= daysOfWeek[i];//paguulit na paghahanap sa isang array upang mahanap ang pinaka mataas na halaga tapos papalitan nito ang maxsales para maging elemento nya ito
            }
            if (weeklySales[i]<minSales){
                minSales= weeklySales[i];worstDay= daysOfWeek[i];//paguulit na paghahanap sa isang array upang mahanap ang pinaka mababa na halaga tapos papalitan nito ang minsales para maging elemento nya ito
            }
        }
        System.out.println("\n---Best and Worst---");
        System.out.println("Best day was "+ bestDay + " with "+ maxSales +" cups.");//paglimbag ng pinaka malakas na araw na pagbenta pati ang halaga nito.
        System.out.println("Slowest day was "+ worstDay + " with "+ minSales +" cups.");//paglimbag ng pinaka mahina na araw na pagbenta pati ang halaga nito.
    }
}
