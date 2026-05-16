package edu.kau.fcit.cpit252.shopping;

  import edu.kau.fcit.cpit252.paymentsStrategy.Payment;
  import java.util.ArrayList;
  import java.util.List;

  public class ShoppingCart {
      List<Product> products;

      public ShoppingCart() { this.products = new ArrayList<Product>(); }

      public List<Product> getProducts() { return products; }
      public void addItem(Product p)     { this.products.add(p); }
      public void removeItem(Product p)  { this.products.remove(p); }

      public double calculateTotal() {
          double sum = 0;
          for (Product p : this.products) sum += p.getPrice();
          return sum;
      }

      public void pay(Payment paymentMethod) {
          paymentMethod.pay(calculateTotal());
      }

      @Override
      public String toString() {
          StringBuilder sb = new StringBuilder();
          for (Product p : this.products) sb.append(p.toString()).append("\n");
          return sb.toString();
      }
  }