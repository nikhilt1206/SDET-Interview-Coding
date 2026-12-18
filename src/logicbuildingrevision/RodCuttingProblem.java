package logicbuildingrevision;

import java.util.ArrayList;
import java.util.Arrays;

public class RodCuttingProblem {
    public static void main(String[] args){
        int[] rods = {1,1,3,4};
        Arrays.sort(rods);
        ArrayList<Integer> rodList = new ArrayList<>();
        ArrayList<Integer> result = new ArrayList<>();
        for(int rod : rods){
            rodList.add(rod);
        }
        while(!rodList.isEmpty()){
            result.add(rodList.size());
            int shortest = rodList.get(0);
            ArrayList<Integer> next = new ArrayList<>();
            for(int rod : rodList){
                if(rod == shortest){
                    //discard it!!!
                }
                else{
                    next.add(rod-shortest);
                }
            }
            rodList = next;
        }
        System.out.println(result);
    }
}
