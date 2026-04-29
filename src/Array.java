public class Array {


    int[] numbers = new int[5];
    int sum=0;

void array() {

    numbers[0]=1;
    numbers[1]=3;
    numbers[2]=5;
    numbers[3]=7;
    numbers[4]=9;


    for(int i=0; i<numbers.length;i++){
        System.out.println(numbers[i]);
        sum+=numbers[i];
    }
    System.out.println("Sum: " + sum);
}

}
