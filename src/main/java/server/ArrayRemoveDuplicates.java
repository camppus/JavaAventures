package server;

public class ArrayRemoveDuplicates {


    public void  execute(int[] numbers) {

        int [] filtered = new int[numbers.length];
        int size = 0;

        for (int i = 0 ; i < numbers.length ; i ++){
            int currentNumber = numbers[i];
            boolean exist = false;
            for( int j = 0 ; j < size ; j ++) {
                if(currentNumber == filtered[j]){
                    exist = true;
                    break;
                }
            }

            if(!exist){
                filtered[size] = currentNumber;
                size++;
            }

        }
        for (int i = 0; i < size; i++) {
            System.out.println(filtered[i]);
        }

    }
}
