public class Main {
    public static void main(String [] args){
        Account a1 = new Account("22222" , "Shezan", 34.6);
     Customer c1 = new Customer( "0124655", a1);
        System.out.println(c1.getAccount().getAccountHolderName());
        System.out.println(c1.getAccount().getAccountName());
        System.out.println();


    }
}
