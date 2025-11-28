public class SentenceAnalyzer {
    public static void main(String[] args) {
        String sentence = "Java Programming is FUN and Powerful!";

        System.out.println("Character count: " + sentence.length()+ "\nLowercase: " + sentence.toLowerCase()+"\nSpaces replaced: " + sentence.replace(" ", "_")+"\nContains 'Java'? : " + sentence.contains("Java"));
        if (sentence.contains("FUN")) {
            System.out.println("'FUN' in lowercase: " + "fun");
        }
    }
}
