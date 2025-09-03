package se.jensen.meiying.oop;

// Rektangel-klass
public class Rectangle {
    private int width;
    private int height;


    public void Calculate(int width, int height) {
        this.width = width;
        this.height = height;

        int area = calculateArea(width, height);
        int perimeter = calculatePerimeter(width, height);
        System.out.println("Area: " + area);
        System.out.println("Perimeter: " + perimeter);
    }

    public int calculateArea(int width, int height) {
        int area = width * height;
        return area;
    }

    public int calculatePerimeter(int width, int height) {
        int perimeter = 2 * (width + height);
        return perimeter;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle();

        rectangle.setWidth(12);
        rectangle.setHeight(6);

        int width = rectangle.getWidth();
        int height = rectangle.getHeight();

        rectangle.Calculate(width, height);

    }
}
