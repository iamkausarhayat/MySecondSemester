package OOPQuestion;
interface refundable{
    public void processRefund();
    public int  getrefundAmount();
}





public class Payment {
  private  int amount;
  private String date;
  private boolean status;  
  public Payment(int amount, String date, boolean status ){
    this.amount = amount;
    this.date = date;
    this.status  = status;
  }
  public int getAmount(){
    return amount;
  }
  public void setAmount(int amount){
    this.amount = amount;
  }
  public String getDate(){
    return date;
  }
  public void setDate(String date){
    this.date = date;
  }
  public boolean getStatus(){
    return status;
  }
  public void setStataus(boolean status){
    this.status = status;
  }
  public void displatPaymentDetail(){
    System.out.println("-----------------------");
    System.out.println("Data:"+ getDate()+".");
    System.out.println("Amount:"+ getAmount()+".");
    System.out.println("Status:"+ getStatus()+".");
    System.out.println("-----------------------");
  }
  public static void main(String[] args) {
    // Test Payment base class
        Payment p1 = new Payment(1500, "2024-11-16", true);
        p1.setAmount(1200);
        p1.setDate("2024-11-17");
        p1.setStataus(true);
        System.out.println("=== Base Payment ===");
        p1.displatPaymentDetail();

        // Test CreditCard payment
        creditCard cc = new creditCard(1200, "12-2-2000", true, "kausar", "12",125);
        System.out.println("\n=== Credit Card Payment ===");
        cc.displatPaymentDetail();
        cc.processRefund();
        System.out.println("Refund Amount: " + cc.getrefundAmount());

        // Test PayPal payment
        PayPalPayment pp = new PayPalPayment(1500, "2024-11-16", true, "john@example.com", 98765);
        System.out.println("\n=== PayPal Payment ===");
        pp.displatPaymentDetail();
        pp.processRefund();
        System.out.println("Refund Amount: " + pp.getrefundAmount());

        // Test Cash payment (no refund)
        cashPayment cp = new cashPayment(500, "2024-11-16", true, 12345);
        System.out.println("\n=== Cash Payment ===");
        cp.displatPaymentDetail();
    }
}



  class creditCard extends Payment implements refundable{
private String CardHolderNo;
   private String cardnumber; 
   private int cvv; 
   public creditCard(int amount, String data, boolean status, String CardHolderNo, String cardnumber, int cvv){
    super(amount, data, status);
    this.CardHolderNo = CardHolderNo;
    this.cardnumber = cardnumber;
    this.cvv  =cvv;
   }
   public String getCardHolderNo(){
    return CardHolderNo;
   }
   public void setCardHolderNo(String CardHolderNo){
    this.CardHolderNo = CardHolderNo;
   }
   public String getCardnumber(){
    return cardnumber; 
   }
   public void setCardnumber(String cardnumber){
    this.cardnumber = cardnumber;
   }
   public int getCvv(){
    return cvv;
   }
   public void setCvv(int cvv){
    this.cvv = cvv;
   }
   public void processRefund(){
    System.out.println("Refund processed to Credit Card");
   }
    public int getrefundAmount(){
      return this.getAmount();
    }
    public void displatPaymentDetail(){
    System.out.println("-----------------------");
    System.out.println("Data:"+ getDate()+".");
    System.out.println("Amount:"+ getAmount()+".");
    System.out.println("Status:"+ getStatus()+".");
    System.out.println("Card Holder No:"+ CardHolderNo);
    System.out.println("Card No:"+ cardnumber);
    System.out.println("Cvv:"+ cvv);
    System.out.println("-----------------------");
  }
  }






class cashPayment extends Payment{
    private int receiptnumber;
    public cashPayment(int amount, String date, boolean status, int receiptnumber){
        super(amount, date, status);
        this.receiptnumber = receiptnumber;
    }
    public int getReceiptnumber(){
        return receiptnumber;
    }
    public void setreceiptnumber(int receiptnumber){
        this.receiptnumber = receiptnumber;
    }
    public void displatPaymentDetail(){
    System.out.println("-----------------------");
    System.out.println("Data:"+ getDate()+".");
    System.out.println("Amount:"+ getAmount()+".");
    System.out.println("Status:"+ getStatus()+".");
    System.out.println("Receipt No:"+ receiptnumber);
    System.out.println("-----------------------");
  }

}




class PayPalPayment extends Payment implements refundable{
    private String email;
    private int transactionID;
    PayPalPayment(int amount, String date, boolean status, String email, int transactionID){
    super(amount, date, status);
    this.transactionID = transactionID;
    this.email = email;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public int getTransactionID(){
        return transactionID;
    }
    public void settransactionID(int transactionID){
        this.transactionID = transactionID;
    }
    public void processRefund(){
    System.out.println("Refund processed to PayPal Card");
   }
    public int getrefundAmount(){
      return this.getAmount();
    }
    public void displatPaymentDetail(){
    System.out.println("-----------------------");
    System.out.println("Data:"+ getDate()+".");
    System.out.println("Amount:"+ getAmount()+".");
    System.out.println("Status:"+ getStatus()+".");
    System.out.println("Email:"+email);
    System.out.println("Transaction ID:"+ transactionID);
    System.out.println("-----------------------");
  }
}

