package logicbuildingrevision;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ListManipulationUsingStream {
    public static void main(String[] args){
        List<Integer> numberList = Arrays.asList(1,22,32,null,12,100);
        //only print numbers which starts from 1 :  1,123,100
        List<Integer> numberList2 =numberList.stream()
                .filter(i-> Objects.nonNull(i))
                .filter(i->i.toString().startsWith("1"))
                .collect(Collectors.toList());
        System.out.println(numberList2);
    }
}
