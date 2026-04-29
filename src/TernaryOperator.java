public class TernaryOperator {

    int number=17;

    void ternary(){
//      if(number%2==0){
//          System.out.println("Even"); // bu genis yazilisidir
//      }else System.out.println("Odd");


        String result =(number%2==0) ? "Even" : "Odd";
        System.out.println(result);
    }
}
