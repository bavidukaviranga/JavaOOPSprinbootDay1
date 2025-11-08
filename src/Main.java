import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Payment c1=new CashOnDelivery(23,"LKR","Complete","bavindu , Matara ");
        Payment b1=new BankTransfer(23,"USD","Failed","BOC","231425242","B21235");
        Payment cc1=new CreditCardPayment(45,"LKR","Complete","1234434","eqc","26/08",2000000.00);
        Payment dc1=new DebitCardPayment(34,"LKR","245555","424532452","Bavindu","27/08",3000000.00);

        c1.processPayment();
        b1.generateReceipt();

        ArrayList<String> paymentsList =new ArrayList<>();

    }
}