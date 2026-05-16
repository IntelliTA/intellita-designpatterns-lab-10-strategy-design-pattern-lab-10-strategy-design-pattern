package edu.kau.fcit.cpit252.paymentsStrategy;

  import java.text.SimpleDateFormat;
  import java.util.Date;
  import java.util.UUID;

  public class PayPalPayment implements Payment {
      private String transactionId;
      private String email;
      public String merchant;
      public Date date;

      public PayPalPayment(String email, String merchant) {
          this.email = email;
          this.merchant = merchant;
          this.date = new Date();
          this.transactionId = UUID.randomUUID().toString();
      }

      @Override
      public void pay(double amount) {
          System.out.println("Paid $" + amount + " using PayPal.");
          System.out.println(this.toString());
      }

      @Override
      public String toString() {
          SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
          return "PayPal Payment:" +
                  "\n\tTransaction Id " + this.transactionId +
                  "\n\tDate: " + sdf.format(this.date) +
                  "\n\tMerchant: " + this.merchant +
                  "\n\tEmail: " + this.email + "\n";
      }
  }