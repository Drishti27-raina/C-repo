
class Payment{
    double pay;
    String pay_id;
    Payment(double pay,String pay_id){
       this. pay=pay;
       this.pay_id=pay_id;
    }
  void  processPayment(double amount){
        System.out.println("pAYMENT OF RS"+amount);
    }
    void  processPayment(double amount,String reference){
        System.out.println("pAYMENT OF RS"+amount+" | Reference : "+reference);
    }

boolean isValidAmount(){
    return pay>0;
}
void processPayment(){
    System.out.println("Processing Payment");
}}
class CreditCardPay extends Payment{
   CreditCardPay(double pay,String pay_id){
     super(pay,pay_id);
    }
   @Override
   void processPayment() {

        if (isValidAmount()) {

            System.out.println("Credit card Payment Successful");

        } else {

            System.out.println("Invalid Payment Amount");
        }
}}
class UPIPay extends Payment{
 
   UPIPay(double pay,String pay_id){
     super(pay,pay_id);
    }
   @Override
   void processPayment() {

        if (isValidAmount()) {

            System.out.println("UPI Payment Successful");

        } else {

            System.out.println("Invalid Payment Amount");
        }
}}
class NetBankingPayment extends Payment{
     NetBankingPayment(double pay,String pay_id) {
        super(pay,pay_id);
    }

    @Override
    void processPayment() {

        if (isValidAmount()) {

            System.out.println("Net Banking Payment Successful");

        } else {

            System.out.println("Invalid Payment Amount");
        }
    }
}
public class S3p10{
    public static void main(String[] args){
        Payment[] p={
            new CreditCardPay(50000,"XCVF"),
            new UPIPay(800,"SDFG6"),
            new NetBankingPayment(46709,"sdfghjk")
        } ;
        for(Payment pay:p){
            pay.processPayment();}
        
    }}
