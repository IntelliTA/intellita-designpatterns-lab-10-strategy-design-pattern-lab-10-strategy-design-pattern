package edu.kau.fcit.cpit252.receiptStrategy;

  import edu.kau.fcit.cpit252.shopping.Product;
  import edu.kau.fcit.cpit252.utils.EmailTemplate;
  import java.util.List;

  public class EmailReceipt extends Receipt {
      private String subject;

      public EmailReceipt(String subject, String recipient, List<Product> products) {
          super(products);
          this.subject = subject;
          this.recipient = recipient;
      }

      @Override
      public void generate() {
          EmailTemplate template = new EmailTemplate();
          String message = template.getEmailTemplate("Our Neighborhood Bakery",
                  this.getId(), this.getIssueDate(), this.getProducts());
          System.out.println("---- Simulated Email ----");
          System.out.println("To: " + this.recipient);
          System.out.println("Subject: " + this.subject);
          System.out.println(message);
          System.out.println("---- End Email ----");
      }
  }