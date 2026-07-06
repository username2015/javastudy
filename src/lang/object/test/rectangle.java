package lang.object.test;

import java.util.Objects;

public class rectangle {

    private int width;
    private  int height;

    public rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public String toString() {
        return "rectangle{" +
                "width=" + width +
                ", height=" + height +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        rectangle rectangle = (rectangle) o;
        return width == rectangle.width && height == rectangle.height;
    }
}
