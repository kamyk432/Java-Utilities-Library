package me.example.math.geometry;

public class Rectangle {

    private float x;
    private float y;
    private float width;
    private float height;

    public Rectangle(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public Rectangle(Rectangle rectangle) {
        this(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
    }

    public Rectangle(float x, float y) {
        this(x, y, 0, 0);
    }

    public Rectangle() {
        this(0, 0, 0, 0);
    }

    public static Rectangle empty() {
        return new Rectangle();
    }

    public static Rectangle ofRectangle(Rectangle rectangle) {
        return new Rectangle(rectangle);
    }

    public static Rectangle ofSize(float width, float height) {
        return new Rectangle(0, 0, width, height);
    }

    public static Rectangle ofPosition(float x, float y) {
        return new Rectangle(x, y, 0, 0);
    }

    public Rectangle moveX(float x) {
        this.x += x;
        return this;
    }

    public Rectangle moveY(float y) {
        this.y += y;
        return this;
    }


    public Rectangle moveRight(float x) {
        return moveX(x);
    }

    public Rectangle moveLeft(float x) {
        return moveX(-x);
    }

    public Rectangle moveUp(float y) {
        return moveY(y);
    }

    public Rectangle moveDown(float y) {
        return moveY(-y);
    }

    public Rectangle setPosition(Rectangle rectangle) {
        this.x = rectangle.getX();
        this.y = rectangle.getY();
        return this;
    }

    public Rectangle setPosition(float x, float y) {
        this.x = x;
        this.y = y;
        return this;
    }

    public Rectangle setCenterX(float x) {
        this.x  = x - width / 2;
        return this;
    }

    public Rectangle setCenterY(float y) {
        this.y = y - height / 2;
        return this;
    }

    public Rectangle setCenter(float x, float y) {
        this.x = x - width / 2;
        this.y = y - height / 2;
        return this;
    }

    public float getCenterX() {
        return x + width/2;
    }

    public float getCenterY() {
        return y + height/2;
    }

    public Rectangle set(Rectangle rect) {
        this.x = rect.x;
        this.y = rect.y;
        this.width = rect.width;
        this.height = rect.height;
        return this;
    }

    public Rectangle set(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        return this;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public float getWidth() {
        return width;
    }

    public float getHeight() {
        return height;
    }

    public Rectangle setX(float x) {
        this.x = x;
        return this;
    }

    public Rectangle setY(float y) {
        this.y = y;
        return this;
    }

    public Rectangle setWidth(float width) {
        this.width = width;
        return this;
    }

    public Rectangle setSize(float width, float height) {
        this.setWidth(width);
        this.setHeight(height);
        return this;
    }

    public Rectangle setSize(float size) {
        this.setWidth(size);
        this.setHeight(size);
        return this;
    }

    public Rectangle addWidth(float width) {
        this.width += width;
        return this;
    }

    public Rectangle setHeight(float height) {
        this.height = height;
        return this;
    }

    public Rectangle addHeight(float height) {
        this.height += height;
        return this;
    }

    public boolean overlapsX(Rectangle rectangle) {
        return
            x < rectangle.x + rectangle.width &&
            x + width > rectangle.x;
    }
    public boolean overlapsY(Rectangle rectangle) {
        return
            y < rectangle.y + rectangle.height &&
            y + height > rectangle.y;
    }

    public boolean overlaps(Rectangle rectangle) {
        return overlapsX(rectangle) && overlapsY(rectangle);
    }

    public boolean containsX(float x) {
        return this.x <= x && x <= this.x + this.width;
    }

    public boolean containsY(float y) {
        return this.y <= y && y <= this.y + this.height;
    }

    public boolean contains(float x, float y) {
        return containsX(x) && containsY(y);
    }

//    public boolean contains(Vector2 vector2) {
//        return contains(vector2.x, vector2.y);
//    }
//todo
    public boolean contains(Rectangle rectangle) {
        float minX = rectangle.x;
        float maxX = minX + rectangle.width;

        float minY = rectangle.y;
        float maxY = minY + rectangle.height;

        return ((minX > x && minX < x + width) && (maxX > x && maxX < x + width))
            && ((minY > y && minY < y + height) && (maxY > y && maxY < y + height));
    }
}
