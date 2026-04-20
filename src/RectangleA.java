/**
 * Maman 12 - Using a class to represent a given rectangle on the Cartesian system.
 *
 * @author Nahum Elbaum
 */
public class RectangleA {
    private int _width, _height;
    private Point _pointSW;

    /**
     * First constructor for objects of class RectangleA Constructs a new rectangle with the specified width, height,
     * and it's south-west corner is (0,0)
     *
     * @param w The rectangle width
     * @param h The rectangle height
     */
    public RectangleA(int w, int h){
        this(new Point(0, 0), w, h);
    }

    /**
     * Second constructor for objects of class RectangleA Construct a new rectangle with the specified width, height
     * and south-west vertex
     *
     * @param sw south-western vertex
     * @param w rectangle width
     * @param h rectangle height
     */
    public RectangleA(Point sw, int w, int h) {
        this._pointSW = new Point(sw);
        this._width = w;
        this._height = h;

        if (w <= 0)
            this._width = 1;
        if (h <= 0)
            this._height = 1;
    }

    /**
     * Third constructor for objects of class RectangleA Construct a new rectangle with the specified south-west vertex
     * and north-east vertex
     *
     * @param sw south-western vertex
     * @param ne north-eastern vertex
     */
    public RectangleA(Point sw, Point ne) {
        this._pointSW = new Point(sw);
        this._width = ne.getX() - sw.getX();
        this._height = ne.getY() - sw.getY();
    }

    /**
     * Copy constructor for objects of class RectangleA Constructs a rectangle using another rectangle
     *
     * @param r The rectangle from which to construct the new object
     */
    public RectangleA(RectangleA r) {
        this(r._pointSW, r._width, r._height);
    }

    /**
     * Returns the width of the rectangle
     *
     * @return the width of the rectangle
     */
    public int getWidth() {
        return _width;
    }

    /**
     * Returns the height of the rectangle
     *
     * @return the height of the rectangle
     */
    public int getHeight() {
        return _height;
    }

    /**
     * Returns the south-west point of the rectangle
     *
     * @return a copy of the s-w point of the rectangle
     */
    public Point getPointSW() {
        return new Point(_pointSW);
    }

    /**
     * Sets the width of the rectangle
     *
     * @param w the width of the rectangle to set to
     */
    public void setWidth(int w) {
        if (w <= 0)
            return;
        this._width = w;
    }

    /**
     * Sets the height of the rectangle
     *
     * @param h the height of the rectangle to set to
     */
    public void setHeight(int h) {
        if (h <= 0)
            return;
        this._height = h;
    }

    /**
     * Sets the South-West point of the rectangle
     *
     * @param p the S-W point of the rectangle to set to
     */
    public void setPointSW(Point p) {
        this._pointSW = new Point(p);
    }

    /**
     * Returns a string representation of the rectangle
     *
     * @return a string represent the rectangle For example: Width=4 Height=6 PointSW=(1,2)
     */
    @Override
    public String toString() {
        return "Width=" + _width + " Height=" + _height + " PointSW=" + _pointSW.toString();
    }

    /**
     * Calculates the perimeter of the rectangle
     *
     * @return The perimeter of the rectangle.
     */
    public int getPerimeter() {
        return 2 * _height + 2 * _width;
    }

    /**
     * Calculates the area of the rectangle
     *
     * @return The area of the rectangle.
     */
    public int getArea() {
        return _width * _height;
    }

    /**
     * Move the rectangle by deltaX in x direction and deltaY in y direction
     *
     * @param deltaX translate the rectangle deltaX in the x direction.
     * @param deltaY translate the rectangle deltaY in the y direction.
     */
    public void move(int deltaX, int deltaY) {
        _pointSW.move(deltaX, deltaY);
    }

    /**
     * Returns true if the given rectangle is equal to this rectangle
     *
     * @param other the rectangle to check equality with
     * @return true if other and this rectangle are equal
     */
    public boolean equals(RectangleA other) {
        return _width == other.getWidth() && _height == other.getHeight() && _pointSW.equals(other.getPointSW());
    }

    /**
     * Returns the length of the rectangle diagonal
     *
     * @return the length of the diagonal of the Rectangle
     */
    public double getDiagonalLength() {
        return Math.sqrt(Math.pow(_width, 2) + Math.pow(_height, 2));
    }

    /**
     * Returns true if the current rectangle is larger than the parameter rectangle
     *
     * @param other another Rectangle to compare with
     * @return true - if the current Rectangle's area is larger than the other Rectangle which received as parameter, false - otherwise
     */
    public boolean isLarger(RectangleA other) {
        return getArea() > other.getArea();
    }

    /**
     * Returns the North-East point of the rectangle
     *
     * @return a copy of the North-East point of the Rectangle
     */
    public Point getPointNE() {
        Point newPoint = new Point(_pointSW);
        newPoint.move(_width, _height);
        return newPoint;
    }

    /**
     * Changes the width to height and vice versa
     */
    public void changeSides() {
        int temp = _height;
        _height = _width;
        _width = temp;
    }

    /**
     * Returns true if the current rectangle is in the parameter rectangle
     *
     * @param r another Rectangle to check with
     * @return true - if the current Rectangle's completely in the other Rectangle which received as parameter, false - otherwise
     */
    public boolean isIn(RectangleA r) {
        return isPointInRectangle(getPointNE(), r) && isPointInRectangle(_pointSW, r);
    }

    /**
     * Returns true if the current rectangle overlaps with the parameter rectangle
     *
     * @param r another Rectangle to check with
     * @return true - if the current Rectangle's overlaps with the other Rectangle which received as parameter even by a single point, false - otherwise
     */
    public boolean overlap(RectangleA r) {
        if (r.getPointSW().isAbove(getPointNE()) || r.getPointSW().isRight(getPointNE()))
            return false;
        if (r.getPointNE().isUnder(_pointSW) || r.getPointNE().isLeft(_pointSW))
            return false;

        return true;
    }

    private boolean isPointInRectangle(Point p, RectangleA rect) {
        Point ne = rect.getPointNE();
        Point sw = rect.getPointSW();
        return !p.isAbove(ne) && !p.isRight(ne) && !p.isUnder(sw) && !p.isLeft(sw);
    }
}