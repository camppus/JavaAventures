package server;

public class PalindromString {

    private  final  String text;
    public PalindromString(String text) {
        this.text = text;
    }

    public static   void main(){
        PalindromString palindromString = new PalindromString("pera");
        IO.println(palindromString.isPalindom() ? "Palindomo" : "Não palindromo");
    }

    public String invert() {
        if(text == null){
            return  null;
        }
        int length = text.length();
        if(length == 0){
            return  null;
        }
        String revesed ="";
        for (int c = length - 1 ; c >= 0; --c){
            revesed += text.charAt(c);
        }
        return  revesed.toString();
    }

    public  boolean isPalindom(){
        String reversed = this.invert();
        return  reversed.equals(text);
    }
}
