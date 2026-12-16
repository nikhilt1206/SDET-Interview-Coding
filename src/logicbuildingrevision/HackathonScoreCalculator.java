package logicbuildingrevision;

import java.util.HashMap;

public class HackathonScoreCalculator {
    public static void main(String[] args){
        String erica = "EMH";
        String bob = "HME";
        if(erica.length()!=bob.length()){
            System.err.println("Length of erica and bob should be same");
            System.exit(0);
        }
        HashMap<Character,Integer> scoreCard = new HashMap<>();
        scoreCard.put('E',1);
        scoreCard.put('M',3);
        scoreCard.put('H',5);
        int erica_final_score=0;
        int bob_final_score=0;
        for(int i=0;i<erica.length();i++){
            char ericaPoint = erica.charAt(i);
            char bobPoint = bob.charAt(i);
            erica_final_score = erica_final_score + scoreCard.get(ericaPoint);
            bob_final_score = bob_final_score + scoreCard.get(bobPoint);
        }
        System.out.println("Erica final score : "+erica_final_score);
        System.out.println("Bob final score : "+bob_final_score);
        if(erica_final_score>bob_final_score){
            System.out.println("Winner : Erica");
        }
        else if(bob_final_score>erica_final_score){
            System.out.println("Winner : Bob");
        }
        else{
            System.out.println("Tie");
        }
    }
}
