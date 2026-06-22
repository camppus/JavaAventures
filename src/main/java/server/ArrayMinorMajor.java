package server;

import java.util.HashMap;
import java.util.Map;

public class ArrayMinorMajor {


    public Map<String , Integer> find(int [] numbers) {
        int minor = numbers[0];
        int major = numbers[0];

        for (int n: numbers) {
            if(n > major) {
                major = n;
            }
            if(n < minor){
                minor =n;
            }
        }

        Map<String, Integer> result = new HashMap<>();

        result.put("major", major);
        result.put("minor", minor);

        return result;
    }
}
