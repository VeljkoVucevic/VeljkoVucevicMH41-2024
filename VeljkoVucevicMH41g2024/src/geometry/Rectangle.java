package geometry;

import java.awt.Graphics;

public class Rectangle extends Shape{

	private Point upperLeft;
	private int width;
	private int height;

	public Rectangle() {

	}

	public Rectangle(Point upperLeft, int width, int height) {
		this.upperLeft = upperLeft;
		this.width = width;
		this.height = height;
	}

	public Rectangle(Point upperLeft, int width, int height, boolean selected) {
		this(upperLeft, width, height);
		this.selected = selected;
	}

	public int area() {
		return height * width;
	}

	public int circuference() {
		return 2 * height + 2 * width;
	}
	
	@Override
	public void draw(Graphics g) {
		g.drawRect(upperLeft.getX(), upperLeft.getY(), width, height);
	}
	
	@Override
	public boolean contains(int x, int y) {
		return (x >= upperLeft.get(X) && x <= upperLeft.get(X) + width) && (y >= upperLeft.get(Y) && y <= upperLeft.get(Y) + height);

	}

	public boolean contains(Point click) {
		return contains(click.get(X), click.get(Y));

	}

	public Point getUpperLeft() {
		return upperLeft;
	}

	public void setUpperLeft(Point upperLeft) {
		this.upperLeft = upperLeft;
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

	@Override
	public void moveTo(int x, int y) {
		upperLeft.moveTo(x,  y);
		
	}

	@Override
	public void moveBy(int byX, int byY) {
		upperLeft.moveBy(byX,  byY);
	}

	@Override
	public boolean containts(int x, int y) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public int compareTo(Shape o) {
		if(o  instanceof Line) {area}
		return 0;
	}

}
