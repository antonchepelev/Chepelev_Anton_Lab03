import java.awt.*;

public class BigRectangleFilter implements Filter {



        @Override
        public boolean accept(Object x){

            if (x instanceof Rectangle) {
                Rectangle rect = (Rectangle) x;
                double width = rect.getWidth();
                double height =rect.getHeight();

                double perimeter = (width * 2) + (height * 2);

                if (perimeter > 10){

                    return true;
                } else {
                    return false;
                }


            }


            return false;
        }







}
