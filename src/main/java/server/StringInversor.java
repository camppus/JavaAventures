package server;

public class StringInversor {

    public String invert(String text) {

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
}
