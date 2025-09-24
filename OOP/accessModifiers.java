public class accessModifiers {
    public static void main(String[] args) {
        BankAccount myAcc = new BankAccount();
        myAcc.username = "GanaSai";
        myAcc.setPasword("gana9989");
    }
}

class BankAccount {
    public String username;
    private String password;

    public void setPasword(String pwd) {
        password = pwd;
    }
}
