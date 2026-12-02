package geometry;

import java.awt.Graphics;

public class Circle extends Shape {
	protected Point center;
	protected int radius;

	public Circle() {

	}

	public Circle(Point center, int radius) {
		this.radius = radius;
		this.center = center;
	}

	public Circle(Point center, int radius, boolean selected) {
		this(center, radius);
		this.selected = selected;
	}

	public double area() {
		return radius * radius * Math.PI;
	}
	
	@Override
	public void draw(Graphics g) {
		g.drawOval(center.getX()-radius,  center.getY()-radius, radius*2, radius*2);
	}
	

	@Override
	public void moveTo(int x, int y) {
		center.moveTo(x,  y);
		
	}

	@Override
	public void moveBy(int byX, int byY) {
		center.moveBy(byX,  byY);
		
	}
	
	@Override
	public boolean contains(int x, int y) {
		return center.distance(new Point(x, y)) <= radius;
	}

	public boolean contains(Point click) {
		return contains (click.getX(), click.getY());
	}

	public double circumference() {
		return 2 * radius * Math.PI;
	}

	public Point getCenter() {
		return center;
	}

	public void setCenter(Point center) {
		this.center = center;
	}

	public int getRadius() {
		return radius;
	}

	public void setRadius(int radius) {
		this.radius = radius;
	}

	@Override
	public int compareTo(Shape o) {
		if(o  instanceof Circle) {
			Circle temp = (Circle) o;
			return (int) (area() - temp.area());
		}
		return 0;
	}

	@Override
	public boolean containts(int x, int y) {
		// TODO Auto-generated method stub
		return false;
	}

}
