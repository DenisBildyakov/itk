public class App {
    public static void main(String[] args) {
        Circle c1 = new Circle(5);
        System.out.println("Circle area: " + c1.area() + ", perimeter: " + c1.perimeter());

        c1.scale(2);
        System.out.println("New area: " + c1.area());

        Circle c2 = new Circle(6);

        double areaInCm = GeometryUtils.toSquareCentimeters(c1.area());
        System.out.println("Circle area in cm²: " + areaInCm);
        int cmp = GeometryUtils.compareAreas(c1, c2);
        System.out.println("Compare areas: " + cmp);
    }
}