package logicbuildingrevision;

public class WordFinder {
    public static void main(String[] args){
        String input = "I love cricket and football";
        //Find the shortest and the longest word in the string
        //Smallest Length word - "I"
        //Longest Length word - "football"
        String[] words = input.split(" ");
        String shortest = words[0];
        String longest = words[0];
        for(String word : words){
            if(word.length()<shortest.length()){
                shortest=word;
            }
            else if(word.length()>longest.length()){
                longest=word;
            }
        }
        System.out.println("Shortest Word : "+shortest);
        System.out.println("Longest Word : "+longest);
    }
}
