package logicbuildingrevision;

public class NameGenerator {
    public static void main(String[] args){
        String[] names = {"Raj","Rahul"};
        //Generate name using 2 words
        int maxLength=0;
        StringBuilder sb = new StringBuilder();
        for(String name : names){
            maxLength = Math.max(maxLength,name.length());
        }
        for(int i=0;i<maxLength;i++){
            for(String name : names){
                if(i<name.length()){
                    sb.append(name.charAt(i));
                }
            }
        }
        System.out.println(sb.toString());
    }
}
