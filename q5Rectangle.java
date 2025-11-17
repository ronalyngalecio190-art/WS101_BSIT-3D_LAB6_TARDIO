// Create a Rectangle class with lenght and width as fields and a method claculateArrea(). Demonstrate creating and using objects of this class.
class Rectangle {

    double length;
    double width;
    // Constructor to initialize rectangle
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    // Method to calculate rectangle area
    double calculateArea() {
        return length * width;
    }
}
// Main class to demonstrate Rectangle usage
public class q5Rectangle {
    public static void main(String[] args) {
        // Create a Rectangle object
        Rectangle rect = new Rectangle(5, 3);
        // Print dimensions
        System.out.println("Length: " + rect.length);
        System.out.println("Width: " + rect.width);
        // Calculate and print area
        double area = rect.calculateArea();
        System.out.println("Rectangle Area: " + area);
    }
}
