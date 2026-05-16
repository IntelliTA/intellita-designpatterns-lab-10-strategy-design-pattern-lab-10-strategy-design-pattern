package edu.kau.fcit.cpit252.receiptStrategy;

  import edu.kau.fcit.cpit252.shopping.Product;
  import java.io.FileWriter;
  import java.io.IOException;
  import java.util.List;

  public class PdfReceipt extends Receipt {
      private String subject;
      private String path;

      public PdfReceipt(String subject, String path, List<Product> products) {
          super(products);
          this.subject = subject;
          this.path = path;
          this.recipient = path;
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

          try (FileWriter fw = new FileWriter(this.path)) {
              fw.write(sb.toString());
              System.out.println("PDF (text) receipt written to: " + this.path);
          } catch (IOException e) {
              System.err.println("Error: Failed to write receipt. Reason: " + e.getMessage());
          }
      }
  }