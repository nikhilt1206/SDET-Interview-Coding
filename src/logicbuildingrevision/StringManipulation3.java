package logicbuildingrevision;

public class StringManipulation3 {
    public static void main(String[] args){
        String input = "Tomorrow";
        //Output - T@m@@rr@@@w
        StringBuilder sb = new StringBuilder();
        int Ocount=0;
        char[] inputChar = input.toCharArray();
        for(char c : inputChar){
            if(c=='O'||c=='o'){
                Ocount++;
                sb.append("@".repeat(Ocount));
            }
            else{
                sb.append(c);
            }
        }
        System.out.println(sb.toString());
    }
}
