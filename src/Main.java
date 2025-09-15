import java.awt.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        Rectangle rect = new Rectangle(5,2);
        BigRectangleFilter bigRectangleFilter = new BigRectangleFilter();

        System.out.println(bigRectangleFilter.accept(rect));

    }
}