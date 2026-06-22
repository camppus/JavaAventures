package server;

import java.util.HashMap;

public class CharCounter {

    public  void  counter(String text) {

        HashMap<Character , Integer> map = new HashMap<>();

        for (int c = 0; c < text.length() - 1 ; c++){

            Character letter = text.charAt(c);

            if(letter == ' '){
                continue;
            }
            boolean contains = map.containsKey(letter);

            if(contains){
                map.put(letter , map.get(letter) + 1);
            }else{
                map.put(letter, 1);
            }

        }

        map.forEach((key , value) -> {
            IO.println("Char : " + key  + " Times : " + value);
        });

    }
}
