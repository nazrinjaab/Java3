public class Combined {

    int[] array= new int[10];

    void combined(){

        array[0]=1;
        array[1]=3;
        array[2]=6;
        array[3]=7;
        array[4]=9;
        array[5]=12;
        array[6]=14;
        array[7]=15;
        array[8]=17;
        array[9]=19;


        for(int number:array) {
            String result = (number % 2 == 0) ? "Even:" + number : "Odd:" + number;
            System.out.println(result);


//            switch (number) {
//                case 1:
//                    System.out.println();
//            }

        }

    }
}
