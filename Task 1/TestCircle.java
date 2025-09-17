public class TestCircle {
    public static void main(String[] args) {
        Circle c1 = new Circle();
        System.out.println("c1: " + c1.toString());
        System.out.println("Area c1: " + c1.getArea());

        Circle c2 = new Circle(2.5);
        System.out.println("\nc2: " + c2.toString());
        System.out.println("Area c2: " + c2.getArea());

        Circle c3 = new Circle(3.0, "blue");
        System.out.println("\nc3: " + c3.toString());
        System.out.println("Area c3: " + c3.getArea());

        System.out.println("\nSebelum setColor, warna c3: " + c3.getColor());
        c3.setColor("green");
        System.out.println("Setelah setColor, warna c3: " + c3.getColor());

        System.out.println("\nDetail objek:");
        System.out.println("c1 -> radius: " + c1.getRadius() + ", color: " + c1.getColor());
        System.out.println("c2 -> radius: " + c2.getRadius() + ", color: " + c2.getColor());
        System.out.println("c3 -> radius: " + c3.getRadius() + ", color: " + c3.getColor());
    }
}
