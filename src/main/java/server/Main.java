package server;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        StringInversor inversor = new StringInversor();
        String inversedText = inversor.invert("pedra");
        CharCounter CharCounter = new CharCounter();
        CharCounter.counter("Essa abordagem é bastante usada por desenvolvedores Java porque deixa a contagem de frequências mais simples e legível.");

        ArraySum ArraySum= new ArraySum();
        ArrayMinorMajor arrayMinorMajor = new ArrayMinorMajor();
        ArrayRemoveDuplicates ArrayRemoveDuplicates = new ArrayRemoveDuplicates();


        int[] numbers  = {1, 2 ,3 ,5 ,4, -23 , 5 , 45, 3};



        IO.println(inversedText);
        PalindromString.main();
        IO.println("Sum " +   ArraySum.sum(numbers));
        IO.println( arrayMinorMajor.find(numbers));
        ArrayRemoveDuplicates.execute(numbers);

    }
}
