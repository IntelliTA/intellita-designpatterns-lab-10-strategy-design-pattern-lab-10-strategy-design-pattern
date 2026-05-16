package edu.kau.fcit.cpit252.utils;

  import edu.kau.fcit.cpit252.shopping.Product;
  import java.text.SimpleDateFormat;
  import java.util.Date;
  import java.util.List;

  public class EmailTemplate {
      public String getEmailTemplate(String title, String invoiceId, Date issueDate, List<Product> products) {
          StringBuilder items = new StringBuilder();
          double total = 0.0;
          for (Product p : products) {
              items.append("<tr class=\"item\"><td>").append(p.getName())
                   .append("</td><td>$").append(p.getPrice()).append("</td></tr>");
              total += p.getPrice();
          }
          items.append("<tr class=\"total\"><td></td><td>Total ").append(total).append("</td></tr>");

          String formattedDate = new SimpleDateFormat("dd-MM-yyyy").format(issueDate);

          return "<!DOCTYPE html><html><head><meta charset=\"utf-8\"/>"
               + "<title>" + title + "</title></head><body>"
               + "<div class=\"invoice-box\"><table>"
               + "<tr><td>Invoice: " + invoiceId + "<br/>Created: " + formattedDate + "</td></tr>"
               + "<tr class=\"heading\"><td>Item</td><td>Price</td></tr>"
               + items.toString()
               + "</table></div></body></html>";
      }
  }