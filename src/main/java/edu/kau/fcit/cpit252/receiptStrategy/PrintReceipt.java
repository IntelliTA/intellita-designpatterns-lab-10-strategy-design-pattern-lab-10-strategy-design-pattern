package edu.kau.fcit.cpit252.receiptStrategy;

  import edu.kau.fcit.cpit252.shopping.Product;
  import java.util.List;

  public class PrintReceipt extends Receipt {
      private String subject;

      public PrintReceipt(String subject, List<Product> products) {
          super(products);
          this.subject = subject;
          this.recipient = "console";
      }

      @Override
      public void generate() {
          StringBuilder sb = new StringBuilder();
          sb.append("\t\t\t").append(this.subject).append("\n");
          sb.append("-----------\t\t\t --------------\n");
          sb.append("Item\t\t\t\t Price\n");
          sb.append("-----------\t\t\t --------------\n");
          double total = 0;
          for (Product p : this.getProducts()) {
              sb.append("\t").append(p.getName()).append("\t\t\t").append(p.getPrice()).append("\n");
              total += p.getPrice();
          }
          sb.append("\t\t\t\t\t Total:\t").append(total);
          System.out.println(sb.toString());
      }
  }