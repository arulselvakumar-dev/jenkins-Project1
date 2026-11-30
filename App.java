public class App {

    public static void main(String[] args) {

        String customer = "Arul Selvakumar";
        double amount = 1000;
        double gstRate = 18;

        double gst = amount * gstRate / 100;
        double total = amount + gst;

        System.out.println("===== BILL DETAILS =====");
        System.out.println("Customer: " + customer);
        System.out.println("Original Amount: Rs." + amount);
        System.out.println("GST (18%): Rs." + gst);
        System.out.println("Final Amount: Rs." + total);
        System.out.println("Payment Status: SUCCESS");
    }
}
