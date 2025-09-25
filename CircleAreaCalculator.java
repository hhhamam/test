public class CircleAreaCalculator {
    public static void main(String[] args) {
        double radius = 5.0;
        double area = calculateCircleArea(radius);
        System.out.printf("半径为 %.2f 的圆的面积是: %.2f%n", radius, area);
    }
    
    public static double calculateCircleArea(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("半径不能为负数");
        }
        return Math.PI * radius * radius;
    }
}