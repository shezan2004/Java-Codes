public class MultiplicationTable {
  static void multiTable(int n){
        for(int i= 1; i<=10; i++){
            System.out.println( n+ " * " + i+ " = "+ i*n);
        }
    }
    public static void main(String[] args) {
        int n=5;
      multiTable(n);
    }
}
