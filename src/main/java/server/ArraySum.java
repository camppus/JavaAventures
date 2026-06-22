package server;

public class ArraySum {


    public  int sum(int[] numbers){

        int result = 0;
        for( int n : numbers){
            result += n;
        }
        return  result;
    }
}
