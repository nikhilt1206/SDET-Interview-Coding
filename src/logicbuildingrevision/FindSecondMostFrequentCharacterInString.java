package logicbuildingrevision;

import java.util.HashMap;
import java.util.Map;

public class FindSecondMostFrequentCharacterInString {
    public static void main(String[] args){
        String input = "aabbbcccc";
        int firstMaxFreq = 0;
        int secondMaxFreq = 0;
        HashMap<Character,Integer> hmap = new HashMap<>();
        for(char c : input.toCharArray()){
            hmap.put(c,hmap.getOrDefault(c,0)+1);
        }
        System.out.println(hmap);
        for(Map.Entry<Character,Integer> data : hmap.entrySet()){
            int currentFreq = data.getValue();
            if(currentFreq>firstMaxFreq){
                secondMaxFreq = firstMaxFreq;
                firstMaxFreq = currentFreq;
            }
            else if(currentFreq>secondMaxFreq && currentFreq<firstMaxFreq){
                secondMaxFreq = currentFreq;
            }
        }
        for(Map.Entry<Character,Integer> data : hmap.entrySet()){
            if(data.getValue()==secondMaxFreq){
                System.out.println(data.getKey()+"-"+data.getValue());
            }
        }
    }
}
