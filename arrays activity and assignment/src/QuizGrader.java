public class QuizGrader {
    public static void main(String[] args){

        char []answerKey=     {'A','C','B','D','A','C','C','B','A','D'};// gummawa ng char array na nagngangalang answerKey na may tamang sagot.
        char []studentAnswers={'A','B','B','D','C','C','C','B','A','A'};//gummawa ng pangalawang char array na nagngangalang studentAnswers na naglalaman ng sagot ng mag-aaral.

        int correctCount = 0;  //pagawa ng integer na variable sa  may pangalan nacorrectCount at lagyan ng halagang 0
        for (int i=0;i<answerKey.length;i++){//paguulit na pag check ng tamang sagot ng bawat index kung parehas o hindi
            if (answerKey[i]==studentAnswers[i]){// pagkumpara ng sagot ng studyante sa tamang sagot.
                correctCount+=1;// pagbibilang ng tamang sagot ng istudyante
            }
        }

        double scorePercentage= ((double)correctCount/answerKey.length)*100;// pagcompute ng percentage ng tamang sagot
        System.out.println("Correct answers: "+ correctCount+ "/10 ");//paglimbag ng tamang sagot ng istudyante
        System.out.println("Percentage of correct answers :" + scorePercentage);//paglimbag ng porsyento ng tamang sagot

        if (scorePercentage>=70){
            System.out.println("Result: Pass");//paglilimbag ng pasado na resulta kung ang porsyento ng tamang sagot ay higit o parehas sa pitong-pu na grado.
        }
        else{
            System.out.println("Result: Fail");}//paglimbag ng bagsak na resulta dahil di umabot ang porsyento ng tamangsagot sa pasadong grado.
    }
}
