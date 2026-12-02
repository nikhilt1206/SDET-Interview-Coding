package logicbuildingrevision;

import java.util.LinkedHashMap;
import java.util.Map;

public class PrintOnlyUniqueCharactersFromString {
    public static void main(String[] args){
        String input = "Programming";
        //output = [P,o,a,i,n]
        Map<Character,Integer> map = new LinkedHashMap<>();
        for(char c : input.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        for(Map.Entry<Character,Integer> data : map.entrySet()){
            if(data.getValue()==1){
                System.out.println(data.getKey());
            }
        }
    }
}
