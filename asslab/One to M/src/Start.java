public class Start {
    public static void main(String args[])
    {
        Customer c1 = new Customer("+880123456678", 5);

        Account a1 = new Account("11111111","OOP1 G",2000.0);

       Account a2 = new Account("OOP1 C","OOP1 C", 2500.0);
        Account a3 = new Account("11111113","OOP2 G",2000.0);
        Account a4 = new Account("11111114","OOP2 I",2500.0);

        Account a5 = new Account("11111115","OOP1 G",2000.0);
        Account a6 = new Account("11111116","OOP1 C",2500.0);
        c1.insertAccount(a1);
        c1.insertAccount(a2);

        c1.insertAccount(a3);
        c1.insertAccount(a4);

        c1.insertAccount(a5);
        c1.insertAccount(a6);

        c1.showAllAccounts();

        c1.removeAccount(a2);

        c1.showAllAccounts();

        c1.removeAccount(a2);

    }
}
