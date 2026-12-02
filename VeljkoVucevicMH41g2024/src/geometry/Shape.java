package geometry;

import java.awt.Graphics;

//interfejs Comparable se koristi za sortiranje i dostupna je  (ne treba je praviti)
public abstract class Shape implements Moveable, Comparable<Shape>{
	
	protected boolean selected;
	
	public Shape() {
		
	}
	
	public Shape(boolean selected) {
		this.selected = selected;
	}
	
	public abstract boolean containts(int x, int y);
	public abstract void draw(Graphics g);
	

	public boolean isSelected() {
		return selected;
	}

	public void setSelected(boolean selected) {
		this.selected = selected;
	}
	
}
