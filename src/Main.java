//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        double creditCardBal = 5000;
        double oneMonthBal = creditCardBal + (creditCardBal * .17);
        double twoMonthBal = oneMonthBal + (creditCardBal * .17);

        System.out.println("The initial credit card balance is " + "$"+ creditCardBal );
        System.out.println("The credit card balance after 1 month "+ "$" + oneMonthBal );
        System.out.println("The credit card balance after 2 month "+ "$" + twoMonthBal );



    }
}