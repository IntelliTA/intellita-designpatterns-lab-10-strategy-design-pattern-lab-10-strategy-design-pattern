package edu.kau.fcit.cpit252.paymentsStrategy;

  import java.text.SimpleDateFormat;
  import java.util.Date;
  import java.util.UUID;

  public class CreditCardPayment implements Payment {
      private String transactionId;
      private String name;
      private String cardNumber;
      private String cvv;
      private String monthYearExpiration;
      private Date date;

      public CreditCardPayment(String name, String cardNumber, String cvv, String monthYearExpiration) {
          this.transactionId = UUID.randomUUID().toString();
          this.name = name;
          this.cardNumber = cardNumber;
          this.cvv = cvv;
          this.monthYearExpiration = monthYearExpiration;
          this.date = new Date();
      }

      @Override
      public void pay(double amount) {
          System.out.println("Paid $" + amount + " using Credit Card.");
          System.out.println(this.toString());
      }

      @Override
      public String toString() {
          SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
          return "Credit Card Payment " +
                  "\n\tTransaction Id: " + this.transactionId +
                  "\n\tDate: " + sdf.format(this.date) +
                  "\n\tCard Number: ****" +
                  this.cardNumber.substring(this.cardNumber.length() - 5, this.cardNumber.length() - 1);
      }
  }