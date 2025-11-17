// Setup: Create an ArrayList of Product objects, where Product has field like name(String) and price (double).
// Activity: 
// Use the stream() method on the list.
// Apply the filter() intermediate operation using a lambda expression to select all products whose price is greater than a specific value provided by the user (e.g., 50.00, 65.00,30.10).
// Use the count() terminal operation to print the total number of expensive products found.
import java.util.ArrayList;
// Produkto class na may name at price
class Produkto {
    String pangalan;
    double presyo;
    // Constructor para sa produkto
    Produkto(String pangalan, double presyo) {
        this.pangalan = pangalan;
        this.presyo = presyo;
    }
    @Override
    public String toString() {
        return pangalan + ": ₱" + presyo;
    }
}
// Main class para ipakita ang paggamit ng stream sa mga produkto
public class q6 {
    public static void main(String[] args) {
        // Gumawa ng listahan ng mga produkto
        ArrayList<Produkto> mgaProdukto = new ArrayList<>();
        mgaProdukto.add(new Produkto("Spaghetti with Coke", 250.00));
        mgaProdukto.add(new Produkto("Carbonara with Coke", 250.00));
        mgaProdukto.add(new Produkto("Fried Chicken Bucket", 599.00));
        mgaProdukto.add(new Produkto("Spaghetti and Fried Chicken Bucket", 999.00));
        mgaProdukto.add(new Produkto("Burger", 50.00));
        // Itakda ang price threshold
        double threshold = 100.00;
        // Bilangin ang mga mamahaling produkto
        long mahalCount = mgaProdukto.stream()
                .filter(produkto -> produkto.presyo > threshold)
                .count();
        System.out.println("Bilang ng mga produkto na higit sa ₱" + threshold + ": " + mahalCount);
        // Ipakita ang mga mamahaling produkto
        System.out.println("\nMga mamahaling produkto:");
        mgaProdukto.stream()
                .filter(produkto -> produkto.presyo > threshold)
                .forEach(System.out::println);
    }
}