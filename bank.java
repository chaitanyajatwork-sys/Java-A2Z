class Balance{
    double balance;

    Balance(double balance){
        if(balance>=0){
            this.balance=balance;
        }else{
            this.balance=0;
        }
    }

    public void Deposit(double depamt){
        if(depamt>0){
            balance=depamt+balance;
            System.out.println("Deposited"+depamt);
        }else{
            System.out.println("Invalid deposit amount");
        }
    }

    public void Withdraw(double withamt){
        if(withamt<=0){
            System.out.println("invalid");
        }else if(withamt>balance){
            System.out.println("insufficient");
        }else{
            balance=balance-withamt;
            System.out.println("Withdrawn"+withamt);
        }
    }
    public double getBalance(){
        return balance;
    }
}

public class bank {
    public static void main(String[] args) {
        Balance b=new Balance(50000);
        b.Deposit(500);
        b.Withdraw(200);
        System.out.println(b.getBalance());


    }
    
}
