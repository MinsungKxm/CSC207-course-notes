/**
 * Represents a rectangle with a width and height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with the given width and height.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculates and returns the area of this rectangle.
   *
   * @return the area of the rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle's dimensions by the given factor.
   *
   * @param factor the multiplier to scale width and height by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Checks whether this rectangle has a strictly larger area than another rectangle.
   *
   * @param other the rectangle to compare against
   * @return true if this rectangle's area is greater than {@code other}'s area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}