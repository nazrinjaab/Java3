public class ForEach {

    int[] numbers = new int[5];
    int max = numbers[0];

    void array() {

        numbers[0] = 1;
        numbers[1] = 3;
        numbers[2] = 5;
        numbers[3] = 7;
        numbers[4] = 9;


        for(int number : numbers){
            System.out.println(number);
            if(number>max){
                max=number;
            }
        }
        System.out.println("max value is:" + max);
    }

}
