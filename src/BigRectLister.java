import java.awt.*;
import java.util.ArrayList;

public class BigRectLister {
    public static void main(String[] args) {

        ArrayList<Rectangle> rectList = new ArrayList<Rectangle>();

        Rectangle rect1 = new Rectangle(2,4);
        Rectangle rect2 = new Rectangle(5,4);
        Rectangle rect3 = new Rectangle(1,1);
        Rectangle rect4 = new Rectangle(4,7);
        Rectangle rect5 = new Rectangle(1,3);
        Rectangle rect6 = new Rectangle(5,3);
        Rectangle rect7 = new Rectangle(10,10);
        Rectangle rect8 = new Rectangle(1,4);
        Rectangle rect9 = new Rectangle(4,1);
        Rectangle rect10 = new Rectangle(2,3);

        rectList.add(rect1);
        rectList.add(rect2);
        rectList.add(rect3);
        rectList.add(rect4);
        rectList.add(rect5);
        rectList.add(rect6);
        rectList.add(rect7);
        rectList.add(rect8);
        rectList.add(rect9);
        rectList.add(rect10);

        for (Rectangle rect: rectList){
            double width = rect.getWidth();
            double height = rect.getHeight();
            double perimeter = (width * 2) + (height * 2);

            BigRectangleFilter bigRectangleFilter = new BigRectangleFilter();
            if (bigRectangleFilter.accept(rect)){
                System.out.println("rectangle "+rect+" has a perimeter of "+perimeter);
            }
        }





    }

}
